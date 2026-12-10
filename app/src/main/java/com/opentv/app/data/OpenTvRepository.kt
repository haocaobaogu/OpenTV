package com.opentv.app.data

import android.content.Context
import com.opentv.app.core.db.FmFavoriteEntity
import com.opentv.app.core.db.LiveChannelEntity
import com.opentv.app.core.db.LiveFavoriteEntity
import com.opentv.app.core.db.OpenTvDatabase
import com.opentv.app.core.db.SearchHistoryEntity
import com.opentv.app.core.db.SettingsDataStore
import com.opentv.app.core.db.VodFavoriteEntity
import com.opentv.app.core.db.VodSiteHealthEntity
import com.opentv.app.core.db.VodWatchRecordEntity
import com.opentv.app.core.network.OpenTvHttpClient
import com.opentv.app.core.search.PinyinUtils
import com.opentv.app.model.AppSettings
import com.opentv.app.model.AspectMode
import com.opentv.app.model.DoubanHotShelf
import com.opentv.app.model.DoubanSubjectMeta
import com.opentv.app.model.FmStation
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.LiveSource
import com.opentv.app.model.SubtitleSearchItem
import com.opentv.app.model.SubtitleStyleSettings
import com.opentv.app.model.UpdateInfo
import com.opentv.app.model.VodAggregatedGroup
import com.opentv.app.model.VodCategory
import com.opentv.app.model.VodEpisode
import com.opentv.app.model.VodFavoriteRecord
import com.opentv.app.model.VodItem
import com.opentv.app.model.VodPageResult
import com.opentv.app.model.VodSite
import com.opentv.app.model.VodWatchRecord
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.net.InetAddress
import java.net.URL
import java.net.URLEncoder
import java.nio.charset.Charset
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import java.util.zip.GZIPInputStream

class OpenTvRepository(
    context: Context,
    private val database: OpenTvDatabase = OpenTvDatabase.getInstance(context.applicationContext),
    private val settingsStore: SettingsDataStore = SettingsDataStore(context.applicationContext)
) {

    private val appContext = context.applicationContext
    private val prefs = appContext.getSharedPreferences("opentv_native_v3", Context.MODE_PRIVATE)

    init {
        VodStreamProber.attachCacheDao(database.vodProbeCacheDao())
    }

    companion object {
        const val FM_LOCAL_CATEGORY = "本省"

        val FM_CATEGORIES: List<String> = listOf(
            "全部",
            "收藏",
            "国家电台",
            "音乐调频",
            "经典怀旧",
            "交通都市",
            "新闻财经",
            "粤语港澳",
            "故事曲艺"
        )

        val BUILTIN_FM_STATIONS: List<FmStation> = listOf(

            FmStation(
                id = "cnr-zgzs",
                name = "中央人民广播电台 中国之声",
                frequencyLabel = "FM 106.1",
                frequencyMhz = 106.1f,
                category = "国家电台",
                region = "全国",
                description = "国家权威综合新闻广播 · 全天整点要闻与深度评论",
                streamUrl = "https://ngcdn001.cnr.cn/live/zgzs/index.m3u8"
            ),
            FmStation(
                id = "cnr-jjzs",
                name = "中央人民广播电台 经济之声",
                frequencyLabel = "FM 96.6",
                frequencyMhz = 96.6f,
                category = "国家电台",
                region = "全国",
                description = "财经资讯、宏观经济与资本市场实时播报",
                streamUrl = "https://ngcdn002.cnr.cn/live/jjzs/index.m3u8"
            ),
            FmStation(
                id = "cnr-yyzs",
                name = "中央人民广播电台 音乐之声",
                frequencyLabel = "FM 90.0",
                frequencyMhz = 90.0f,
                category = "国家电台",
                region = "全国",
                description = "MusicRadio 华语流行金曲与音乐榜单全天轮播",
                streamUrl = "https://ngcdn001.cnr.cn/live/yyzs/index.m3u8"
            ),
            FmStation(
                id = "cri-news",
                name = "CRI 环球资讯广播",
                frequencyLabel = "FM 90.5",
                frequencyMhz = 90.5f,
                category = "国家电台",
                region = "全国",
                description = "国际热点连线、环球时事与双语文化视角",
                streamUrl = "https://sk.cri.cn/905.m3u8"
            ),
            FmStation(
                id = "cri-chinaplus",
                name = "China Plus Radio",
                frequencyLabel = "AM 846",
                frequencyMhz = null,
                category = "国家电台",
                region = "全国",
                description = "英文综合资讯与当代生活对话电台",
                streamUrl = "https://sk.cri.cn/am846.m3u8"
            ),
            FmStation(
                id = "cctv15-audio",
                name = "CCTV-15 音乐频道伴音",
                frequencyLabel = "央视伴音",
                frequencyMhz = null,
                category = "国家电台",
                region = "全国",
                description = "央视音乐频道现场演播室与精选音乐伴音",
                streamUrl = "https://piccpndali.v.myalicdn.com/audio/cctv15_2.m3u8"
            ),

            FmStation(
                id = "sh-101",
                name = "上海动感 101",
                frequencyLabel = "FM 101.7",
                frequencyMhz = 101.7f,
                category = "音乐调频",
                region = "上海",
                description = "东方风云榜 · 华语与欧美流行热歌人气音乐台",
                streamUrl = "https://lhttp-hw.qtfm.cn/live/274/64k.mp3",
                fallbackUrls = listOf("https://lhttp.qtfm.cn/live/274/64k.mp3")
            ),
            FmStation(
                id = "bj-music",
                name = "北京音乐广播",
                frequencyLabel = "FM 97.4",
                frequencyMhz = 97.4f,
                category = "音乐调频",
                region = "北京",
                description = "中国歌曲排行榜与都市流行音乐直播频率",
                streamUrl = "https://lhttp.qtfm.cn/live/332/64k.mp3"
            ),
            FmStation(
                id = "sz-971",
                name = "深圳飞扬 971",
                frequencyLabel = "FM 97.1",
                frequencyMhz = 97.1f,
                category = "音乐调频",
                region = "深圳",
                description = "鹏城人气音乐调频 · 新歌推荐与夜色陪伴",
                streamUrl = "https://lhttp.qtfm.cn/live/1271/64k.mp3"
            ),
            FmStation(
                id = "zj-music",
                name = "浙江音乐调频 动听 968",
                frequencyLabel = "FM 96.8",
                frequencyMhz = 96.8f,
                category = "音乐调频",
                region = "浙江",
                description = "江南品质好音乐 · 都市轻听觉与华语流行",
                streamUrl = "https://lhttp.qtfm.cn/live/4522/64k.mp3"
            ),
            FmStation(
                id = "hn-mango",
                name = "湖南音乐之声 芒果音乐台",
                frequencyLabel = "FM 89.3",
                frequencyMhz = 89.3f,
                category = "音乐调频",
                region = "湖南",
                description = "活力流行热歌、综艺金曲与年轻电台互动",
                streamUrl = "https://lhttp-hw.qtfm.cn/live/4979/64k.mp3"
            ),
            FmStation(
                id = "hn-955",
                name = "湖南金鹰 955",
                frequencyLabel = "FM 95.5",
                frequencyMhz = 95.5f,
                category = "音乐调频",
                region = "湖南",
                description = "轻松娱乐音乐与都市生活资讯全天候广播",
                streamUrl = "https://rscdn.ajmide.com/r_1700/nglive_1700.m3u8"
            ),

            FmStation(
                id = "sh-loveradio",
                name = "上海 Love Radio",
                frequencyLabel = "FM 103.7",
                frequencyMhz = 103.7f,
                category = "经典怀旧",
                region = "上海",
                description = "最爱金曲榜 · 经典华语情歌与温暖都市伴随",
                streamUrl = "https://lhttp-hw.qtfm.cn/live/273/64k.mp3",
                fallbackUrls = listOf("https://lhttp.qtfm.cn/live/273/64k.mp3")
            ),
            FmStation(
                id = "sh-947",
                name = "上海经典 947",
                frequencyLabel = "FM 94.7",
                frequencyMhz = 94.7f,
                category = "经典怀旧",
                region = "上海",
                description = "国内知名古典音乐频率 · 交响、室内乐与轻古典",
                streamUrl = "https://lhttp-hw.qtfm.cn/live/267/64k.mp3",
                fallbackUrls = listOf("https://lhttp.qtfm.cn/live/267/64k.mp3")
            ),
            FmStation(
                id = "js-music",
                name = "江苏经典流行音乐广播",
                frequencyLabel = "FM 97.5",
                frequencyMhz = 97.5f,
                category = "经典怀旧",
                region = "江苏",
                description = "跨越年代的华语怀旧老歌与经典翻唱精选",
                streamUrl = "https://lhttp.qtfm.cn/live/4938/64k.mp3"
            ),
            FmStation(
                id = "xmly-895",
                name = "怀旧音乐广播 89.5",
                frequencyLabel = "FM 89.5",
                frequencyMhz = 89.5f,
                category = "经典怀旧",
                region = "安徽",
                description = "80/90 年代国粤语老歌全天循环精选",
                streamUrl = "https://live.ximalaya.com/radio-first-page-app/live/2629/64.m3u8"
            ),
            FmStation(
                id = "xmly-80s",
                name = "80 后音悦台",
                frequencyLabel = "网络 FM",
                frequencyMhz = null,
                category = "经典怀旧",
                region = "全国",
                description = "青春记忆里的华语磁带与 CD 时代经典歌单",
                streamUrl = "https://live.ximalaya.com/radio-first-page-app/live/2684/64.m3u8?transcode=ts"
            ),
            FmStation(
                id = "asiafm-classic",
                name = "AsiaFM 亚洲经典台",
                frequencyLabel = "网络 FM",
                frequencyMhz = null,
                category = "经典怀旧",
                region = "华语",
                description = "24 小时不间断华语怀旧经典金曲电台",
                streamUrl = "https://lhttp.qingting.fm/live/5021912/64k.mp3"
            ),

            FmStation(
                id = "bj-traffic",
                name = "北京交通广播",
                frequencyLabel = "FM 103.9",
                frequencyMhz = 103.9f,
                category = "交通都市",
                region = "北京",
                description = "一路畅通 · 首都实时路况与王牌脱口秀广播",
                streamUrl = "https://lhttp.qtfm.cn/live/336/64k.mp3",
                fallbackUrls = listOf("https://brtv-radiolive.rbc.cn/alive/fm1039.m3u8")
            ),
            FmStation(
                id = "sh-traffic",
                name = "上海交通广播",
                frequencyLabel = "FM 105.7",
                frequencyMhz = 105.7f,
                category = "交通都市",
                region = "上海",
                description = "申城实时交通路况、汽车生活与城市应急服务",
                streamUrl = "https://lhttp-hw.qtfm.cn/live/266/64k.mp3",
                fallbackUrls = listOf("https://lhttp.qtfm.cn/live/266/64k.mp3")
            ),
            FmStation(
                id = "gd-yangcheng",
                name = "广东羊城交通台",
                frequencyLabel = "FM 105.2",
                frequencyMhz = 105.2f,
                category = "交通都市",
                region = "广东",
                description = "大湾区高人气粤语交通与都市资讯广播",
                streamUrl = "https://lhttp.qtfm.cn/live/1262/64k.mp3"
            ),
            FmStation(
                id = "sz-traffic",
                name = "深圳交通频率",
                frequencyLabel = "FM 106.2",
                frequencyMhz = 106.2f,
                category = "交通都市",
                region = "深圳",
                description = "快乐 1062 · 深圳实时路况与早晚高峰陪伴",
                streamUrl = "https://lhttp.qtfm.cn/live/1272/64k.mp3"
            ),
            FmStation(
                id = "zj-traffic",
                name = "浙江交通之声",
                frequencyLabel = "FM 93.0",
                frequencyMhz = 93.0f,
                category = "交通都市",
                region = "浙江",
                description = "FM93 浙江高速与城市出行信息实时连线",
                streamUrl = "https://lhttp.qtfm.cn/live/4519/64k.mp3",
                fallbackUrls = listOf("http://ali-m-l.cztv.com/channels/lantian/fm93/128k.m3u8")
            ),
            FmStation(
                id = "sc-traffic",
                name = "四川交通广播",
                frequencyLabel = "FM 101.7",
                frequencyMhz = 101.7f,
                category = "交通都市",
                region = "四川",
                description = "巴蜀出行指南、四川高速路况与幽默互动节目",
                streamUrl = "https://lhttp.qtfm.cn/live/4886/64k.mp3",
                fallbackUrls = listOf("https://lhttp.qtfm.cn/live/4904/64k.mp3")
            ),
            FmStation(
                id = "cd-traffic",
                name = "成都交通文艺广播",
                frequencyLabel = "FM 91.4",
                frequencyMhz = 91.4f,
                category = "交通都市",
                region = "成都",
                description = "蓉城生活、美食地图与轻松文艺伴随广播",
                streamUrl = "https://lhttp-hw.qtfm.cn/live/4891/64k.mp3"
            ),
            FmStation(
                id = "hn-traffic",
                name = "河南交通广播",
                frequencyLabel = "FM 104.1",
                frequencyMhz = 104.1f,
                category = "交通都市",
                region = "河南",
                description = "中原出行伴侣 · 实时路况与民生热线直通车",
                streamUrl = "https://stream.hndt.com/live/jiaotong/playlist.m3u8"
            ),
            FmStation(
                id = "sx-traffic",
                name = "陕西交通广播",
                frequencyLabel = "FM 91.6",
                frequencyMhz = 91.6f,
                category = "交通都市",
                region = "陕西",
                description = "三秦畅行 916 · 西安都市路况与西北文化漫谈",
                streamUrl = "https://lhttp.qtfm.cn/live/1601/64k.mp3"
            ),
            FmStation(
                id = "fj-traffic",
                name = "福建交通广播",
                frequencyLabel = "FM 100.7",
                frequencyMhz = 100.7f,
                category = "交通都市",
                region = "福建",
                description = "八闽路况播报与东南沿海生活服务广播",
                streamUrl = "https://lhttp.qtfm.cn/live/1733/64k.mp3"
            ),
            FmStation(
                id = "ah-traffic",
                name = "安徽交通广播",
                frequencyLabel = "FM 90.8",
                frequencyMhz = 90.8f,
                category = "交通都市",
                region = "安徽",
                description = "908 徽常畅通 · 安徽高速与城市生活服务",
                streamUrl = "https://lhttp.qtfm.cn/live/1949/64k.mp3"
            ),

            FmStation(
                id = "bj-news",
                name = "北京新闻广播",
                frequencyLabel = "FM 94.5",
                frequencyMhz = 94.5f,
                category = "新闻财经",
                region = "北京",
                description = "京城权威时政民生新闻与深度专题访谈",
                streamUrl = "https://lhttp.qtfm.cn/live/339/64k.mp3"
            ),
            FmStation(
                id = "cd-econ",
                name = "成都经济广播",
                frequencyLabel = "FM 105.6",
                frequencyMhz = 105.6f,
                category = "新闻财经",
                region = "成都",
                description = "西部财经资讯、消费理财与商业前沿观察",
                streamUrl = "https://lhttp-hw.qtfm.cn/live/1121/64k.mp3"
            ),

            FmStation(
                id = "gd-music",
                name = "广东音乐之声",
                frequencyLabel = "FM 99.3",
                frequencyMhz = 99.3f,
                category = "粤语港澳",
                region = "广东",
                description = "粤语流行榜、岭南音乐文化与粤港金曲直播",
                streamUrl = "https://lhttp.qtfm.cn/live/1260/64k.mp3"
            ),
            FmStation(
                id = "gd-zj",
                name = "广东珠江经济台",
                frequencyLabel = "FM 97.4",
                frequencyMhz = 97.4f,
                category = "粤语港澳",
                region = "广东",
                description = "粤语财经资讯、珠三角民生与经典粤曲节目",
                streamUrl = "https://lhttp.qtfm.cn/live/1259/64k.mp3"
            ),
            FmStation(
                id = "rthk-1",
                name = "香港电台第一台 RTHK 1",
                frequencyLabel = "FM 92.6",
                frequencyMhz = 92.6f,
                category = "粤语港澳",
                region = "香港",
                description = "香港电台粤语新闻、时事清谈与城市生活广播",
                streamUrl = "https://rthkradio1-live.akamaized.net/hls/live/2035313/radio1/master.m3u8"
            ),
            FmStation(
                id = "asiafm-canto",
                name = "AsiaFM 亚洲粤语台",
                frequencyLabel = "网络 FM",
                frequencyMhz = null,
                category = "粤语港澳",
                region = "粤语",
                description = "24 小时纯正港乐粤语金曲与经典电影原声",
                streamUrl = "http://yyt.asiafm.net:8000/asiafm"
            ),

            FmStation(
                id = "bj-art",
                name = "北京文艺广播",
                frequencyLabel = "FM 87.6",
                frequencyMhz = 87.6f,
                category = "故事曲艺",
                region = "北京",
                description = "相声小品、评书名段与轻松都市文艺夜话",
                streamUrl = "https://lhttp.qtfm.cn/live/333/64k.mp3"
            ),
            FmStation(
                id = "sh-story",
                name = "上海故事广播",
                frequencyLabel = "FM 107.2",
                frequencyMhz = 107.2f,
                category = "故事曲艺",
                region = "上海",
                description = "经典长篇小说连播、评话滑稽与睡前好故事",
                streamUrl = "https://lhttp-hw.qtfm.cn/live/269/64k.mp3",
                fallbackUrls = listOf("https://lhttp.qtfm.cn/live/269/64k.mp3")
            ),
            FmStation(
                id = "ajmd-story",
                name = "阿基米德故事会",
                frequencyLabel = "网络 FM",
                frequencyMhz = null,
                category = "故事曲艺",
                region = "全国",
                description = "精品有声小说、人文传奇与夜间助眠故事电台",
                streamUrl = "https://lhttp.qtfm.cn/live/20500182/64k.mp3"
            ),
            FmStation(
                id = "ajmd-803",
                name = "刑警 803 广播剧",
                frequencyLabel = "网络 FM",
                frequencyMhz = null,
                category = "故事曲艺",
                region = "上海",
                description = "国民经典悬疑侦探广播剧 24 小时连播",
                streamUrl = "https://rscdn.ajmide.com/r_3827/ng3827.m3u8"
            ),
            FmStation(
                id = "ajmd-history",
                name = "历史档案电台",
                frequencyLabel = "网络 FM",
                frequencyMhz = null,
                category = "故事曲艺",
                region = "全国",
                description = "中外历史风云、档案解密与人文纪实讲述",
                streamUrl = "https://rscdn.ajmide.com/r_3179/nglive_3179.m3u8"
            ),
            FmStation(
                id = "jn-story",
                name = "济南故事广播",
                frequencyLabel = "FM 104.3",
                frequencyMhz = 104.3f,
                category = "故事曲艺",
                region = "山东",
                description = "齐鲁书场、评书相声与温情有声剧场",
                streamUrl = "https://lhttp.qtfm.cn/live/1672/64k.mp3"
            )
        )

        fun parseFmFrequencyMhz(text: String): Float? {
            val fmMatch = Regex("""(?i)(?:FM\s*|调频\s*)(\d{2,3}(?:\.\d)?)""").find(text)
            val raw = fmMatch?.groupValues?.getOrNull(1)?.toFloatOrNull()
            if (raw != null && raw in 87.0f..108.5f) return raw
            return null
        }

        private val PROVINCE_CITY_ALIASES: Map<String, List<String>> = mapOf(
            "北京" to listOf("北京"),
            "上海" to listOf("上海"),
            "天津" to listOf("天津"),
            "重庆" to listOf("重庆", "chongqing", "chungking", "万州", "涪陵", "北碚"),
            "四川" to listOf("四川", "成都"),
            "广东" to listOf("广东", "广州", "深圳", "珠江", "佛山", "珠海"),
            "陕西" to listOf("陕西", "西安"),
            "浙江" to listOf("浙江", "杭州", "宁波", "温州"),
            "江苏" to listOf("江苏", "南京", "苏州", "无锡"),
            "湖北" to listOf("湖北", "武汉"),
            "湖南" to listOf("湖南", "长沙"),
            "福建" to listOf("福建", "福州", "厦门"),
            "山东" to listOf("山东", "济南", "青岛"),
            "河南" to listOf("河南", "郑州"),
            "安徽" to listOf("安徽", "合肥"),
            "辽宁" to listOf("辽宁", "沈阳", "大连"),
            "河北" to listOf("河北", "石家庄"),
            "山西" to listOf("山西", "太原"),
            "江西" to listOf("江西", "南昌"),
            "黑龙江" to listOf("黑龙江", "哈尔滨"),
            "吉林" to listOf("吉林", "长春"),
            "云南" to listOf("云南", "昆明"),
            "贵州" to listOf("贵州", "贵阳"),
            "广西" to listOf("广西", "南宁"),
            "海南" to listOf("海南", "海口", "三亚"),
            "甘肃" to listOf("甘肃", "兰州"),
            "新疆" to listOf("新疆", "乌鲁木齐"),
            "内蒙古" to listOf("内蒙古", "呼和浩特"),
            "宁夏" to listOf("宁夏", "银川"),
            "青海" to listOf("青海", "西宁"),
            "西藏" to listOf("西藏", "拉萨"),
            "香港" to listOf("香港"),
            "澳门" to listOf("澳门"),
            "台湾" to listOf("台湾", "台北")
        )

        fun normalizeProvinceName(raw: String): String {
            var s = raw.trim()
            if (s.isEmpty()) return ""
            val suffixes = listOf(
                "特别行政区",
                "维吾尔自治区",
                "壮族自治区",
                "回族自治区",
                "自治区",
                "省",
                "市"
            )
            for (suffix in suffixes) {
                if (s.endsWith(suffix) && s.length > suffix.length) {
                    s = s.removeSuffix(suffix)
                    break
                }
            }
            return s.trim()
        }

        fun matchesProvince(station: FmStation, province: String): Boolean {
            val clean = normalizeProvinceName(province)
            if (clean.isEmpty()) return false
            val keywords = PROVINCE_CITY_ALIASES[clean] ?: listOf(clean)
            val haystack = "${station.region} ${station.name}".lowercase(Locale.US)
            return keywords.any { kw -> haystack.contains(kw.lowercase(Locale.US)) }
        }

        fun filterFmStations(
            stations: List<FmStation>,
            category: String,
            query: String,
            favoriteIds: Set<String>,
            localProvince: String = ""
        ): List<FmStation> {
            val cleanQ = query.trim().lowercase(Locale.US)
            return stations.filter { st ->
                val catOk = when (category) {
                    "全部", "" -> true
                    "收藏" -> st.id in favoriteIds
                    FM_LOCAL_CATEGORY -> localProvince.isNotBlank() && matchesProvince(st, localProvince)
                    else -> st.category == category
                }
                if (!catOk) return@filter false
                if (cleanQ.isEmpty()) return@filter true
                st.name.lowercase(Locale.US).contains(cleanQ) ||
                    st.frequencyLabel.lowercase(Locale.US).contains(cleanQ) ||
                    st.region.lowercase(Locale.US).contains(cleanQ) ||
                    st.category.lowercase(Locale.US).contains(cleanQ) ||
                    st.description.lowercase(Locale.US).contains(cleanQ)
            }
        }

        fun normalizeVodTitle(title: String): String {
            return title
                .trim()
                .lowercase(Locale.US)
                .replace(Regex("""[\s·•\-_:：,，.。!！?？'"“”‘’()（）\[\]【】《》/\\]+"""), "")
        }

        fun matchesVodSearchQuery(item: VodItem, keyword: String): Boolean {
            val clean = keyword.trim()
            if (clean.isEmpty()) return true
            val normalizedWhole = normalizeVodTitle(clean)
            val tokens = clean.split(Regex("\\s+"))
                .map { normalizeVodTitle(it) }
                .filter { it.isNotEmpty() }
            if (tokens.isEmpty() && normalizedWhole.isEmpty()) return true
            val haystack = buildString {
                append(normalizeVodTitle(item.title))
                append('|')
                append(normalizeVodTitle(item.actors))
                append('|')
                append(normalizeVodTitle(item.typeName))
            }
            if (normalizedWhole.isNotEmpty() && haystack.contains(normalizedWhole)) return true
            return tokens.isNotEmpty() && tokens.all { haystack.contains(it) }
        }

        fun aggregateVodItems(items: List<VodItem>): List<VodAggregatedGroup> {
            if (items.isEmpty()) return emptyList()
            val buckets = LinkedHashMap<String, MutableList<VodItem>>()
            for (item in items) {
                val key = normalizeVodTitle(item.title).ifBlank { item.id }
                buckets.getOrPut(key) { mutableListOf() }.add(item)
            }
            return buckets.map { (key, list) ->
                // Deduplicate same siteId keeping the entry with the most episodes
                val bySite = LinkedHashMap<String, VodItem>()
                for (entry in list) {
                    val existing = bySite[entry.siteId]
                    if (existing == null || entry.episodes.size > existing.episodes.size) {
                        bySite[entry.siteId] = entry
                    }
                }
                val variants = bySite.values.sortedWith(
                    compareByDescending<VodItem> { it.episodes.size }
                        .thenByDescending { it.posterUrl.isNotBlank() }
                        .thenByDescending { it.summary.length }
                )
                val primary = variants.firstOrNull { it.posterUrl.isNotBlank() } ?: variants.first()
                VodAggregatedGroup(
                    normalizedKey = key,
                    primary = primary,
                    variants = variants
                )
            }
        }

        fun deduplicateVodHistory(records: List<VodWatchRecord>): List<VodWatchRecord> {
            if (records.size <= 1) return records.take(20)
            val sorted = records.sortedByDescending { it.updatedAt }
            val merged = LinkedHashMap<String, VodWatchRecord>()
            for (r in sorted) {
                val key = normalizeVodTitle(r.title).ifBlank { r.itemId }
                val existing = merged[key]
                if (existing == null) {
                    merged[key] = r
                } else if (existing.posterUrl.isBlank() && r.posterUrl.isNotBlank()) {
                    merged[key] = existing.copy(posterUrl = r.posterUrl)
                }
            }
            return merged.values.take(20)
        }

        fun deduplicateVodFavorites(records: List<VodFavoriteRecord>): List<VodFavoriteRecord> {
            if (records.size <= 1) return records.take(60)
            val sorted = records.sortedByDescending { it.savedAt }
            val merged = LinkedHashMap<String, VodFavoriteRecord>()
            for (r in sorted) {
                val key = normalizeVodTitle(r.title).ifBlank { r.itemId }
                val existing = merged[key]
                if (existing == null) {
                    merged[key] = r
                } else if (existing.posterUrl.isBlank() && r.posterUrl.isNotBlank()) {
                    merged[key] = existing.copy(posterUrl = r.posterUrl)
                }
            }
            return merged.values.take(60)
        }

        private const val GITHUB_REPO = "haocaobaogu/OpenTV"

        val GITHUB_UPDATE_PROXY_PREFIXES = listOf(
            "https://hk.gh-proxy.org/",
            "https://gh-proxy.org/",
            "https://ghfast.top/",
            "https://gh-proxy.com/"
        )

        val GITHUB_RAW_PROXY_PREFIXES = listOf(
            "https://hk.gh-proxy.org/",
            "https://gh-proxy.org/",
            "https://ghfast.top/",
            "https://gh-proxy.net/",
            "https://ghproxy.net/",
            "https://gh.bravetimes.cn/",
            "https://gh-proxy.com/"
        )

        fun normalizeGithubRawUrl(url: String): String? {
            val trimmed = url.trim()
            if (trimmed.isEmpty()) return null
            val rawGithubPrefix = "https://raw.githubusercontent.com/"
            val allKnownPrefixes = GITHUB_RAW_PROXY_PREFIXES + listOf(
                "https://mirror.ghproxy.com/"
            )
            var stripped = trimmed
            for (prefix in allKnownPrefixes) {
                if (stripped.startsWith(prefix, ignoreCase = true)) {
                    stripped = stripped.removePrefix(prefix)
                    break
                }
            }
            if (stripped.startsWith(rawGithubPrefix)) {
                return stripped
            }
            val gitMirrorPrefix = "https://raw.gitmirror.com/"
            if (stripped.startsWith(gitMirrorPrefix)) {
                return rawGithubPrefix + stripped.removePrefix(gitMirrorPrefix)
            }
            val ghBlobMatch = Regex("""^https://github\.com/([^/]+)/([^/]+)/(?:raw|blob)/(.+)$""").find(stripped)
            if (ghBlobMatch != null) {
                val (owner, repo, rest) = ghBlobMatch.destructured
                return "$rawGithubPrefix$owner/$repo/$rest"
            }
            return null
        }

        fun buildGithubMirrors(url: String, preferredProxyPrefix: String? = null): List<String> {
            val rawUrl = normalizeGithubRawUrl(url) ?: return listOf(url)
            val matchedPrefix = GITHUB_RAW_PROXY_PREFIXES.firstOrNull { url.startsWith("$it$rawUrl") }
            val rest = rawUrl.removePrefix("https://raw.githubusercontent.com/")
            val isOwnHourlySources = rest.startsWith("$GITHUB_REPO/main/sources/")
            val parts = rest.split("/", limit = 4)
            val gitMirror = if (parts.size == 4) {
                "https://raw.gitmirror.com/${parts[0]}/${parts[1]}/${parts[2]}/${parts[3]}"
            } else null
            val jsd = if (!isOwnHourlySources && parts.size == 4) {
                "https://fastly.jsdelivr.net/gh/${parts[0]}/${parts[1]}@${parts[2]}/${parts[3]}"
            } else null
            return buildList {
                if (!preferredProxyPrefix.isNullOrBlank() && preferredProxyPrefix in GITHUB_RAW_PROXY_PREFIXES) {
                    add("$preferredProxyPrefix$rawUrl")
                }
                if (matchedPrefix != null) {
                    add("$matchedPrefix$rawUrl")
                }
                GITHUB_RAW_PROXY_PREFIXES.forEach { prefix ->
                    add("$prefix$rawUrl")
                }
                if (gitMirror != null) add(gitMirror)
                if (jsd != null) add(jsd)
                add(rawUrl)
            }.distinct()
        }

        fun buildGithubFallbackMirrors(url: String): List<String> {
            val rawUrl = normalizeGithubRawUrl(url) ?: return emptyList()
            val rest = rawUrl.removePrefix("https://raw.githubusercontent.com/")
            val parts = rest.split("/", limit = 4)
            if (parts.size != 4) return emptyList()
            val slug = "${parts[0]}/${parts[1]}@${parts[2]}/${parts[3]}"
            return listOf(
                "https://fastly.jsdelivr.net/gh/$slug",
                "https://cdn.jsdelivr.net/gh/$slug",
                "https://gcore.jsdelivr.net/gh/$slug"
            )
        }

        fun buildUpdateCandidateUrls(originUrl: String): List<String> {
            val trimmed = originUrl.trim()
            if (trimmed.isEmpty()) return emptyList()
            val normalizedOrigin = GITHUB_UPDATE_PROXY_PREFIXES.firstOrNull { trimmed.startsWith(it) }
                ?.let { prefix -> trimmed.removePrefix(prefix) }
                ?: trimmed
            if (!normalizedOrigin.startsWith("https://github.com/")) {
                return listOf(trimmed)
            }
            return buildList {
                GITHUB_UPDATE_PROXY_PREFIXES.forEach { prefix ->
                    add("$prefix$normalizedOrigin")
                }
                add(normalizedOrigin)
            }.distinct()
        }

        const val REMOTE_MANIFEST_URL =
            "https://hk.gh-proxy.org/https://raw.githubusercontent.com/$GITHUB_REPO/main/sources/manifest.json"

        const val REMOTE_LIVE_M3U_URL =
            "https://hk.gh-proxy.org/https://raw.githubusercontent.com/$GITHUB_REPO/main/sources/live-cn.m3u"

        const val NIUBIHU_CONFIG_URL =
            "https://gh-proxy.org/https://raw.githubusercontent.com/niubihu1/tvbox/main/1.json"

        private const val CONFIG_MEMO_TTL_MS = 10L * 60L * 1000L

        private const val KEY_LIVE_CHANNELS_CACHE = "live_channels_cache_json"
        private const val KEY_LIVE_CHANNELS_CACHED_AT = "live_channels_cached_at"

        private const val KEY_LIVE_SOURCES_CACHE = "live_sources_cache_json"
        private const val KEY_LIVE_SOURCES_CACHED_AT = "live_sources_cached_at"

        private const val KEY_VOD_SITES_CACHE = "vod_sites_cache_json"
        private const val KEY_VOD_SITES_CACHED_AT = "vod_sites_cached_at"

        private const val KEY_CLOUD_SOURCES_VERSION = "cloud_sources_synced_version"
        private const val CLOUD_SOURCES_VERSION = "cloud_manifest_v2"

        const val LIVE_CACHE_TTL_MS = 6L * 60L * 60L * 1000L

        const val VOD_CACHE_TTL_MS = 6L * 60L * 60L * 1000L

        val CATEGORY_ORDER = listOf(
            "央视",
            "央视频超清",
            "卫视",
            "地方台",
            "少儿",
            "教育",
            "港澳台",
            "影视剧场",
            "体育竞技",
            "新闻资讯",
            "精选直播",
            "综合频道"
        )

        private val BLOCKED_ADULT_REGEX = Regex(
            "(成人|伦理|福利|色情|三级|情色|写真|里番|禁片|肉蒲|涩情|涩图|涩漫|黄片|苍井|麻豆|偷拍|自拍|无码|有码|人妻|熟女|萝莉|丝袜|制服诱惑|巨乳|SM调教|18\\+|18禁|R18|AV女优|鸡坤|奶香|大奶|嘿嘿|滴滴|裤佬|乐播|老鸭|草榴|杏吧|丝瓜|秋葵|探花|番号|香奶|淫|污|玉兔|森林采集|奥斯卡采集|火速采集|午夜福利|午夜剧场|午夜伦理|美少女自拍|selive|fl\\.m3u|dadiapi|danaizi|naixx|jkunzy|heiapi|ddapi|wsyzy|sebo|avzy|155api|huosuapi|slapibf|apiyutu|aosikazy|gdlsp|kxgav|pgxdy|fhapi9|apilj|\\b(?:PORN|XXX|HENTAI|NSFW|ADULT|SEX|PLAYBOY|BRAZZERS)\\b)",
            RegexOption.IGNORE_CASE
        )
        private val BLOCKED_POLITICAL_REGEX = Regex(
            "(新唐人|大纪元|希望之声|法轮|明慧|干净世界|神韵|美国之音|自由亚洲|自由时报|民视新闻|三立新闻|年代新闻|壹电视|东森政治|看中国|阿波罗网|禁闻|翻墙|六四|反共|台独|港独|藏独|疆独|大外宣|政论|政治敏感|\\b(?:NTDTV|NTD|Epoch\\s*Times|SOH|VOA|RFA)\\b)",
            RegexOption.IGNORE_CASE
        )

        fun isUnsafeContent(text: String): Boolean {
            if (text.isBlank()) return false
            return BLOCKED_ADULT_REGEX.containsMatchIn(text) || BLOCKED_POLITICAL_REGEX.containsMatchIn(text)
        }

        private val BLOATED_MV_LIVE_SOURCE_REGEX = Regex(
            "(音乐台|现场\\s*mv|ktv|21dtv|mv\\s*合集|/songs/|best-fan/iptv-sources|guovin/iptv-api|\\bguovin\\b)",
            RegexOption.IGNORE_CASE
        )

        fun isBloatedMvLiveSource(name: String, url: String = ""): Boolean {
            return BLOATED_MV_LIVE_SOURCE_REGEX.containsMatchIn("$name $url")
        }

        const val DEFAULT_LIVE_SOURCE_ID = "builtin-bestfan-cn-all-status"

        fun liveSourcePriority(source: LiveSource): Int = 0

        val DEFAULT_CLOUD_LIVE_SOURCE = LiveSource(
            id = "curated-live-cn",
            name = "云端精选央视卫视",
            url = REMOTE_LIVE_M3U_URL,
            description = "GitHub 代理加速 · 云端实测优选直播源",
            enabled = true,
            builtin = true
        )

        val BUILTIN_LIVE_SOURCES: List<LiveSource> = emptyList()

        val BUILTIN_VOD_SITES: List<VodSite> = emptyList()

        val CURATED_EXTRA_VOD_SITES: List<VodSite> = listOf(
            VodSite(
                id = "curated-dyttzy",
                name = "电影天堂",
                api = "http://caiji.dyttzyapi.com/api.php/provide/vod/",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (电影天堂)",
                enabled = true,
                builtin = true
            ),
            VodSite(
                id = "curated-jszyapi-com",
                name = "极速资源",
                api = "https://jszyapi.com/api.php/provide/vod/",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (极速资源)",
                enabled = true,
                builtin = true
            ),
            VodSite(
                id = "curated-ffzy",
                name = "非凡资源",
                api = "https://api.ffzyapi.com/api.php/provide/vod/",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (非凡资源)",
                enabled = true,
                builtin = true
            ),
            VodSite(
                id = "curated-zuid",
                name = "最大资源",
                api = "https://api.zuidapi.com/api.php/provide/vod/",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (最大资源)",
                enabled = true,
                builtin = true
            ),
            VodSite(
                id = "curated-mdzy",
                name = "魔都资源",
                api = "https://www.mdzyapi.com/api.php/provide/vod/",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (魔都资源)",
                enabled = true,
                builtin = true
            ),
            VodSite(
                id = "curated-360zy",
                name = "360资源",
                api = "https://360zy.com/api.php/provide/vod/",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (360资源)",
                enabled = true,
                builtin = true
            ),
            VodSite(
                id = "curated-ruyi",
                name = "如意资源",
                api = "https://cj.rycjapi.com/api.php/provide/vod/",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (如意资源)",
                enabled = true,
                builtin = true
            ),
            VodSite(
                id = "curated-bfzy",
                name = "暴风资源",
                api = "https://bfzyapi.com/api.php/provide/vod/",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (暴风资源)",
                enabled = true,
                builtin = true
            ),
            VodSite(
                id = "curated-lzi",
                name = "量子资源",
                api = "https://cj.lziapi.com/api.php/provide/vod/",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (量子资源)",
                enabled = true,
                builtin = true
            ),
            VodSite(
                id = "curated-ikun",
                name = "iKun资源",
                api = "https://ikunzyapi.com/api.php/provide/vod/from/ikm3u8/at/json",
                description = "ZIP0 优选直连 · 高清 m3u8 点播源 (iKun资源)",
                enabled = true,
                builtin = true
            )
        )

        fun canonicalVodRootHost(apiUrl: String): String {
            val host = runCatching { URL(apiUrl.trim()).host.lowercase(Locale.US) }.getOrNull().orEmpty()
            return host
                .removePrefix("www.")
                .removePrefix("api.")
                .removePrefix("cj.")
                .removePrefix("caiji.")
        }

        private val TIER1_VOD_HOSTS = listOf(
            "xiguazy.tv",
            "dyttzyapi.com",
            "jszyapi.com",
            "bfzyapi.com",
            "ffzyapi.com",
            "lziapi.com",
            "rycjapi.com",
            "mdzyapi.com",
            "360zy.com",
            "zuidapi.com",
            "ikunzyapi.com"
        )

        fun tier1VodBonusMs(api: String): Int {
            val lower = api.lowercase(Locale.US)
            return if (TIER1_VOD_HOSTS.any { lower.contains(it) }) 1500 else 0
        }

        fun rankVodSitesByQuality(sites: List<VodSite>): List<VodSite> =
            sites.sortedBy { it.latencyMs - tier1VodBonusMs(it.api) }

        private val LOOPBACK_HOST_REGEX = Regex("^(127\\.|10\\.|192\\.168\\.|172\\.(1[6-9]|2\\d|3[01])\\.|localhost$|0\\.0\\.0\\.0$|\\[::1]$)")

        private val SHANGHAI_TZ: TimeZone = TimeZone.getTimeZone("Asia/Shanghai")

        fun latestUpstreamSlotMs(nowMs: Long): Long {
            val cal = Calendar.getInstance(SHANGHAI_TZ, Locale.US).apply {
                timeInMillis = nowMs
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val slot0430Today = (cal.clone() as Calendar).apply {
                set(Calendar.HOUR_OF_DAY, 4)
                set(Calendar.MINUTE, 30)
            }.timeInMillis
            val slot1630Today = (cal.clone() as Calendar).apply {
                set(Calendar.HOUR_OF_DAY, 16)
                set(Calendar.MINUTE, 30)
            }.timeInMillis
            return when {
                nowMs >= slot1630Today -> slot1630Today
                nowMs >= slot0430Today -> slot0430Today
                else -> (cal.clone() as Calendar).apply {
                    add(Calendar.DAY_OF_YEAR, -1)
                    set(Calendar.HOUR_OF_DAY, 16)
                    set(Calendar.MINUTE, 30)
                }.timeInMillis
            }
        }

        fun nextUpstreamSlotMs(nowMs: Long): Long {
            val cal = Calendar.getInstance(SHANGHAI_TZ, Locale.US).apply {
                timeInMillis = nowMs
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val slot0430Today = (cal.clone() as Calendar).apply {
                set(Calendar.HOUR_OF_DAY, 4)
                set(Calendar.MINUTE, 30)
            }.timeInMillis
            val slot1630Today = (cal.clone() as Calendar).apply {
                set(Calendar.HOUR_OF_DAY, 16)
                set(Calendar.MINUTE, 30)
            }.timeInMillis
            return when {
                nowMs < slot0430Today -> slot0430Today
                nowMs < slot1630Today -> slot1630Today
                else -> (cal.clone() as Calendar).apply {
                    add(Calendar.DAY_OF_YEAR, 1)
                    set(Calendar.HOUR_OF_DAY, 4)
                    set(Calendar.MINUTE, 30)
                }.timeInMillis
            }
        }

        fun isCacheStaleForSchedule(cachedAtMs: Long, nowMs: Long = System.currentTimeMillis()): Boolean {
            if (cachedAtMs <= 0L) return true
            return (nowMs - cachedAtMs) >= LIVE_CACHE_TTL_MS
        }
    }

    fun loadFavorites(): Set<String> = prefs.getStringSet("live_favorites", emptySet())?.toSet() ?: emptySet()

    fun saveFavorites(ids: Set<String>) {
        prefs.edit().putStringSet("live_favorites", ids).apply()
    }

    fun loadLastLiveChannelId(): String? = prefs.getString("last_live_channel_id", null)

    fun saveLastLiveChannelId(channelId: String) {
        prefs.edit().putString("last_live_channel_id", channelId).apply()
    }

    fun loadChildLockPin(): String = prefs.getString("child_lock_pin", "1234") ?: "1234"

    fun saveChildLockPin(pin: String) {
        prefs.edit().putString("child_lock_pin", pin).apply()
    }

    fun loadSettings(): AppSettings {
        val aspectName = prefs.getString("aspect_mode", AspectMode.CONTAIN.name) ?: AspectMode.CONTAIN.name
        val aspect = runCatching { AspectMode.valueOf(aspectName) }.getOrDefault(AspectMode.CONTAIN)
        val vodAspectName = prefs.getString("vod_aspect_mode", AspectMode.CONTAIN.name) ?: AspectMode.CONTAIN.name
        val vodAspect = runCatching { AspectMode.valueOf(vodAspectName) }.getOrDefault(AspectMode.CONTAIN)
        return AppSettings(
            highestQuality = prefs.getBoolean("highest_quality", true),
            aspectMode = aspect,
            vodAspectMode = vodAspect,
            playbackRate = prefs.getFloat("playback_rate", 1.0f),
            autoFailover = prefs.getBoolean("auto_failover", true),
            autoPlayNextEpisode = prefs.getBoolean("auto_next_ep", true),
            autoCheckUpdate = prefs.getBoolean("auto_check_update", true),
            loudnessBalance = prefs.getBoolean("loudness_balance", true),
            alwaysOnClock = prefs.getBoolean("always_on_clock", true),
            subtitleStyle = SubtitleStyleSettings(
                enabled = prefs.getBoolean("sub_enabled", true),
                fontSizeSp = prefs.getInt("sub_font_size_sp", 24).coerceIn(16, 40),
                textColorArgb = prefs.getLong("sub_text_color", 0xFFFFFFFFL),
                bgAlpha = prefs.getFloat("sub_bg_alpha", 0.45f).coerceIn(0f, 0.85f),
                bottomMarginDp = prefs.getInt("sub_bottom_margin_dp", 48).coerceIn(16, 160),
                hasOutline = prefs.getBoolean("sub_has_outline", true),
                isBold = prefs.getBoolean("sub_is_bold", true)
            )
        )
    }

    fun saveSettings(s: AppSettings) {
        prefs.edit()
            .putBoolean("highest_quality", s.highestQuality)
            .putString("aspect_mode", s.aspectMode.name)
            .putString("vod_aspect_mode", s.vodAspectMode.name)
            .putFloat("playback_rate", s.playbackRate)
            .putBoolean("auto_failover", s.autoFailover)
            .putBoolean("auto_next_ep", s.autoPlayNextEpisode)
            .putBoolean("auto_check_update", s.autoCheckUpdate)
            .putBoolean("loudness_balance", s.loudnessBalance)
            .putBoolean("always_on_clock", s.alwaysOnClock)
            .putBoolean("sub_enabled", s.subtitleStyle.enabled)
            .putInt("sub_font_size_sp", s.subtitleStyle.fontSizeSp)
            .putLong("sub_text_color", s.subtitleStyle.textColorArgb)
            .putFloat("sub_bg_alpha", s.subtitleStyle.bgAlpha)
            .putInt("sub_bottom_margin_dp", s.subtitleStyle.bottomMarginDp)
            .putBoolean("sub_has_outline", s.subtitleStyle.hasOutline)
            .putBoolean("sub_is_bold", s.subtitleStyle.isBold)
            .apply()
    }

    fun mergeLiveSourcesWithBuiltins(upstream: List<LiveSource>): List<LiveSource> {
        val merged = LinkedHashMap<String, LiveSource>()
        val seenUrls = HashSet<String>()
        BUILTIN_LIVE_SOURCES.forEach { src ->
            merged[src.id] = src
            seenUrls.add(src.url.trim().lowercase(Locale.US))
        }
        upstream.forEach { src ->
            if (isBloatedMvLiveSource(src.name, src.url) || isUnsafeContent("${src.name} ${src.url}")) {
                return@forEach
            }
            val normUrl = src.url.trim().lowercase(Locale.US)
            if (normUrl.isNotEmpty() && !seenUrls.add(normUrl) && !merged.containsKey(src.id)) {
                return@forEach
            }
            merged[src.id] = src
        }
        val disabled = loadDisabledLiveSourceIds()
        return merged.values.map { it.copy(enabled = it.enabled && it.id !in disabled) }
    }

    fun loadLiveSources(): List<LiveSource> {
        val cached = loadCachedLiveSources()
        val effective = if (cached.isNotEmpty()) cached else listOf(DEFAULT_CLOUD_LIVE_SOURCE)
        return mergeLiveSourcesWithBuiltins(effective)
    }

    fun hasSyncedCloudSources(): Boolean =
        prefs.getString(KEY_CLOUD_SOURCES_VERSION, "") == CLOUD_SOURCES_VERSION

    fun markCloudSourcesSynced() {
        prefs.edit().putString(KEY_CLOUD_SOURCES_VERSION, CLOUD_SOURCES_VERSION).apply()
    }

    fun loadCachedLiveSources(): List<LiveSource> {
        val raw = prefs.getString(KEY_LIVE_SOURCES_CACHE, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val id = o.optString("id", "")
                    val url = o.optString("url", "")
                    if (id.isBlank() || url.isBlank()) continue
                    add(
                        LiveSource(
                            id = id,
                            name = o.optString("name", id),
                            url = url,
                            description = o.optString("description", ""),
                            enabled = o.optBoolean("enabled", true),
                            builtin = true,
                            latencyMs = o.optInt("latencyMs", 0),
                            userAgent = o.optString("userAgent", ""),
                            logoTemplate = o.optString("logoTemplate", "")
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveCachedLiveSources(sources: List<LiveSource>) {
        runCatching {
            val arr = JSONArray()
            sources.forEach { s ->
                arr.put(
                    JSONObject().apply {
                        put("id", s.id)
                        put("name", s.name)
                        put("url", s.url)
                        put("description", s.description)
                        put("enabled", s.enabled)
                        put("latencyMs", s.latencyMs)
                        put("userAgent", s.userAgent)
                        put("logoTemplate", s.logoTemplate)
                    }
                )
            }
            prefs.edit()
                .putString(KEY_LIVE_SOURCES_CACHE, arr.toString())
                .putLong(KEY_LIVE_SOURCES_CACHED_AT, System.currentTimeMillis())
                .apply()
        }
    }

    fun liveSourcesCacheTimestampMs(): Long = prefs.getLong(KEY_LIVE_SOURCES_CACHED_AT, 0L)

    fun liveSourcesCacheAgeMs(): Long {
        val at = prefs.getLong(KEY_LIVE_SOURCES_CACHED_AT, 0L)
        return if (at <= 0L) Long.MAX_VALUE else System.currentTimeMillis() - at
    }

    fun loadCachedLiveChannels(): List<LiveChannel> {
        val raw = prefs.getString(KEY_LIVE_CHANNELS_CACHE, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.optJSONObject(i) ?: continue
                    val routesArr = o.optJSONArray("routes") ?: continue
                    val routes = buildList {
                        for (j in 0 until routesArr.length()) {
                            val u = routesArr.optString(j, "")
                            if (u.isNotBlank()) add(u)
                        }
                    }
                    if (routes.isEmpty()) continue
                    add(
                        LiveChannel(
                            id = o.optString("id"),
                            name = o.optString("name"),
                            category = o.optString("category"),
                            routes = routes,
                            number = o.optInt("number"),
                            logoUrl = o.optString("logoUrl")
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveCachedLiveChannels(channels: List<LiveChannel>) {
        runCatching {
            val arr = JSONArray()
            channels.forEach { c ->
                arr.put(
                    JSONObject().apply {
                        put("id", c.id)
                        put("name", c.name)
                        put("category", c.category)
                        put("number", c.number)
                        put("logoUrl", c.logoUrl)
                        put("routes", JSONArray().apply { c.routes.forEach { put(it) } })
                    }
                )
            }
            prefs.edit()
                .putString(KEY_LIVE_CHANNELS_CACHE, arr.toString())
                .putLong(KEY_LIVE_CHANNELS_CACHED_AT, System.currentTimeMillis())
                .apply()
        }
    }

    fun liveCacheTimestampMs(): Long = prefs.getLong(KEY_LIVE_CHANNELS_CACHED_AT, 0L)

    fun liveCacheAgeMs(): Long {
        val at = prefs.getLong(KEY_LIVE_CHANNELS_CACHED_AT, 0L)
        return if (at <= 0L) Long.MAX_VALUE else System.currentTimeMillis() - at
    }

    fun loadCachedVodSites(): List<VodSite> {
        val raw = prefs.getString(KEY_VOD_SITES_CACHE, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            val out = mutableListOf<VodSite>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val api = o.optString("api", "")
                val id = o.optString("id", "")
                if (api.isBlank() || id.isBlank()) continue
                val catArr = o.optJSONArray("categories")
                val cats = buildList {
                    if (catArr != null) {
                        for (j in 0 until catArr.length()) {
                            val c = catArr.optString(j, "").trim()
                            if (c.isNotEmpty()) add(c)
                        }
                    }
                }
                out.add(
                    VodSite(
                        id = id,
                        name = o.optString("name", id),
                        api = api,
                        description = o.optString("description", ""),
                        enabled = o.optBoolean("enabled", true),
                        builtin = true,
                        latencyMs = o.optInt("latencyMs", 0),
                        categories = cats
                    )
                )
            }
            out
        }.getOrDefault(emptyList())
    }

    fun saveCachedVodSites(sites: List<VodSite>) {
        runCatching {
            val arr = JSONArray()
            sites.forEach { s ->
                arr.put(
                    JSONObject().apply {
                        put("id", s.id)
                        put("name", s.name)
                        put("api", s.api)
                        put("description", s.description)
                        put("enabled", s.enabled)
                        put("latencyMs", s.latencyMs)
                        put("categories", JSONArray().apply { s.categories.forEach { put(it) } })
                    }
                )
            }
            prefs.edit()
                .putString(KEY_VOD_SITES_CACHE, arr.toString())
                .putLong(KEY_VOD_SITES_CACHED_AT, System.currentTimeMillis())
                .apply()
        }
    }

    fun vodCacheTimestampMs(): Long = prefs.getLong(KEY_VOD_SITES_CACHED_AT, 0L)

    fun vodCacheAgeMs(): Long {
        val at = prefs.getLong(KEY_VOD_SITES_CACHED_AT, 0L)
        return if (at <= 0L) Long.MAX_VALUE else System.currentTimeMillis() - at
    }

    fun loadVodHistory(): List<VodWatchRecord> {
        val raw = prefs.getString("vod_history_json", null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            val list = mutableListOf<VodWatchRecord>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val id = o.optString("itemId", "")
                val title = o.optString("title", "")
                if (id.isBlank() || title.isBlank()) continue
                list.add(
                    VodWatchRecord(
                        itemId = id,
                        title = title,
                        siteId = o.optString("siteId", ""),
                        siteName = o.optString("siteName", ""),
                        posterUrl = o.optString("posterUrl", ""),
                        episodeIdx = o.optInt("episodeIdx", 0),
                        episodeName = o.optString("episodeName", "第1集"),
                        positionMs = o.optLong("positionMs", 0L),
                        durationMs = o.optLong("durationMs", 0L),
                        updatedAt = o.optLong("updatedAt", 0L)
                    )
                )
            }
            deduplicateVodHistory(list)
        }.getOrDefault(emptyList())
    }

    fun saveVodHistory(records: List<VodWatchRecord>) {
        val arr = JSONArray()
        deduplicateVodHistory(records).forEach { r ->
            arr.put(JSONObject().apply {
                put("itemId", r.itemId)
                put("title", r.title)
                put("siteId", r.siteId)
                put("siteName", r.siteName)
                put("posterUrl", r.posterUrl)
                put("episodeIdx", r.episodeIdx)
                put("episodeName", r.episodeName)
                put("positionMs", r.positionMs)
                put("durationMs", r.durationMs)
                put("updatedAt", r.updatedAt)
            })
        }
        prefs.edit().putString("vod_history_json", arr.toString()).apply()
    }

    fun clearVodHistory() {
        prefs.edit().remove("vod_history_json").apply()
    }

    fun loadVodFavorites(): List<VodFavoriteRecord> {
        val raw = prefs.getString("vod_favorites_json", null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            val list = mutableListOf<VodFavoriteRecord>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val id = o.optString("itemId", "")
                val title = o.optString("title", "")
                if (id.isBlank() || title.isBlank()) continue
                list.add(
                    VodFavoriteRecord(
                        itemId = id,
                        title = title,
                        siteId = o.optString("siteId", ""),
                        siteName = o.optString("siteName", ""),
                        posterUrl = o.optString("posterUrl", ""),
                        typeName = o.optString("typeName", ""),
                        year = o.optString("year", ""),
                        remarks = o.optString("remarks", ""),
                        savedAt = o.optLong("savedAt", 0L)
                    )
                )
            }
            deduplicateVodFavorites(list)
        }.getOrDefault(emptyList())
    }

    fun saveVodFavorites(records: List<VodFavoriteRecord>) {
        val arr = JSONArray()
        deduplicateVodFavorites(records).forEach { r ->
            arr.put(JSONObject().apply {
                put("itemId", r.itemId)
                put("title", r.title)
                put("siteId", r.siteId)
                put("siteName", r.siteName)
                put("posterUrl", r.posterUrl)
                put("typeName", r.typeName)
                put("year", r.year)
                put("remarks", r.remarks)
                put("savedAt", r.savedAt)
            })
        }
        prefs.edit().putString("vod_favorites_json", arr.toString()).apply()
    }

    fun clearVodFavorites() {
        prefs.edit().remove("vod_favorites_json").apply()
    }

    fun loadSearchHistory(): List<String> {
        val raw = prefs.getString("vod_search_history_json", null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            val list = mutableListOf<String>()
            for (i in 0 until arr.length()) {
                val kw = arr.optString(i, "").trim()
                if (kw.isNotEmpty() && !isUnsafeContent(kw) && kw !in list) {
                    list.add(kw)
                }
            }
            list.take(12)
        }.getOrDefault(emptyList())
    }

    fun saveSearchHistory(keywords: List<String>) {
        val arr = JSONArray()
        keywords
            .map { it.trim() }
            .filter { it.isNotEmpty() && !isUnsafeContent(it) }
            .distinct()
            .take(12)
            .forEach { arr.put(it) }
        prefs.edit().putString("vod_search_history_json", arr.toString()).apply()
    }

    fun clearSearchHistory() {
        prefs.edit().remove("vod_search_history_json").apply()
    }

    fun loadDisabledVodSiteIds(): Set<String> =
        prefs.getStringSet("disabled_vod_sites", emptySet())?.toSet() ?: emptySet()

    fun saveDisabledVodSiteIds(ids: Set<String>) {
        prefs.edit().putStringSet("disabled_vod_sites", ids).apply()
    }

    fun loadDisabledLiveSourceIds(): Set<String> =
        prefs.getStringSet("disabled_live_sources", emptySet())?.toSet() ?: emptySet()

    fun saveDisabledLiveSourceIds(ids: Set<String>) {
        prefs.edit().putStringSet("disabled_live_sources", ids).apply()
    }

    fun loadFmFavorites(): Set<String> =
        prefs.getStringSet("fm_favorites_v1", emptySet())?.toSet() ?: emptySet()

    fun saveFmFavorites(ids: Set<String>) {
        prefs.edit().putStringSet("fm_favorites_v1", ids).apply()
    }

    fun loadLastFmStationId(): String? = prefs.getString("last_fm_station_id", null)

    fun saveLastFmStationId(id: String) {
        prefs.edit().putString("last_fm_station_id", id).apply()
    }

    suspend fun fetchNiubihuVodSitesFast(force: Boolean = false): List<VodSite> = withContext(Dispatchers.IO) {
        loadNiubihuConfig(force = force)?.vodSites.orEmpty()
    }

    suspend fun fetchCloudVodSitesFast(force: Boolean = false): Pair<List<VodSite>, Boolean> = withContext(Dispatchers.IO) {
        val cfg = loadNiubihuConfig(force = force)
        if (cfg != null) cfg.vodSites to cfg.fromCloudManifest else emptyList<VodSite>() to false
    }

    suspend fun fetchNiubihuVodSitesPublic(force: Boolean = false): List<VodSite> = withContext(Dispatchers.IO) {
        val parsed = loadNiubihuConfig(force = force)?.vodSites.orEmpty()
        if (parsed.isEmpty()) emptyList() else probeAndRankVodSites(parsed)
    }

    suspend fun fetchNiubihuLiveSourcesPublic(force: Boolean = false): List<LiveSource> = withContext(Dispatchers.IO) {
        val cloud = loadNiubihuConfig(force = force)?.liveSources.orEmpty()
        val merged = LinkedHashMap<String, LiveSource>()
        BUILTIN_LIVE_SOURCES.forEach { merged[it.id] = it }
        cloud.forEach { src ->
            if (merged.values.none { it.url == src.url }) {
                merged[src.id] = src
            }
        }
        merged.values.toList()
    }

    private data class NiubihuConfig(
        val vodSites: List<VodSite>,
        val liveSources: List<LiveSource>,
        val fromCloudManifest: Boolean = false
    )

    private data class CachedVodPage(
        val result: VodPageResult,
        val cachedAtMs: Long
    )

    private val configMutex = Mutex()
    @Volatile
    private var configMemo: NiubihuConfig? = null
    @Volatile
    private var configMemoAt: Long = 0L
    @Volatile
    private var lastWinningGithubProxyPrefix: String? = null
    private val inlineLiveChannelMap = ConcurrentHashMap<String, List<ParsedLiveEntry>>()
    private val vodCategoriesMemo = ConcurrentHashMap<String, List<VodCategory>>()
    private val vodPageMemo = ConcurrentHashMap<String, CachedVodPage>()

    private fun rememberWinningGithubProxy(candidateUrl: String) {
        val matched = GITHUB_RAW_PROXY_PREFIXES.firstOrNull { candidateUrl.startsWith(it) }
        if (matched != null) {
            lastWinningGithubProxyPrefix = matched
        }
    }

    fun prewarmHostDns(url: String) {
        OpenTvHttpClient.prewarmHost(url)
    }

    suspend fun migrateLegacyPrefsIfNeeded() = withContext(Dispatchers.IO) {
        if (settingsStore.isMigrated()) return@withContext
        runCatching {
            settingsStore.saveSettings(loadSettings())
            loadLastLiveChannelId()?.let { settingsStore.saveLastLiveChannelId(it) }
            loadLastFmStationId()?.let { settingsStore.saveLastFmStationId(it) }
            settingsStore.saveChildLockPin(loadChildLockPin())

            val favs = loadFavorites()
            if (favs.isNotEmpty()) database.liveFavoriteDao().replaceAll(favs)

            val fmFavs = loadFmFavorites()
            if (fmFavs.isNotEmpty()) database.fmFavoriteDao().replaceAll(fmFavs)

            val channels = loadCachedLiveChannels()
            if (channels.isNotEmpty()) saveCachedLiveChannelsAsync(channels)

            val history = loadVodHistory()
            if (history.isNotEmpty()) saveVodHistoryAsync(history)

            val vodFavs = loadVodFavorites()
            if (vodFavs.isNotEmpty()) saveVodFavoritesAsync(vodFavs)

            val searchHist = loadSearchHistory()
            if (searchHist.isNotEmpty()) saveSearchHistoryAsync(searchHist)

            settingsStore.markMigrated()
        }
    }

    suspend fun loadSettingsAsync(): AppSettings = settingsStore.loadSettings()
    suspend fun saveSettingsAsync(s: AppSettings) {
        settingsStore.saveSettings(s)
        saveSettings(s)
    }

    suspend fun loadLastLiveChannelIdAsync(): String? = settingsStore.loadLastLiveChannelId() ?: loadLastLiveChannelId()
    suspend fun saveLastLiveChannelIdAsync(channelId: String) {
        settingsStore.saveLastLiveChannelId(channelId)
        saveLastLiveChannelId(channelId)
    }

    suspend fun loadLastFmStationIdAsync(): String? = settingsStore.loadLastFmStationId() ?: loadLastFmStationId()
    suspend fun saveLastFmStationIdAsync(id: String) {
        settingsStore.saveLastFmStationId(id)
        saveLastFmStationId(id)
    }

    suspend fun loadChildLockPinAsync(): String = settingsStore.loadChildLockPin()
    suspend fun saveChildLockPinAsync(pin: String) {
        settingsStore.saveChildLockPin(pin)
        saveChildLockPin(pin)
    }

    suspend fun loadFavoritesAsync(): Set<String> = withContext(Dispatchers.IO) {
        database.liveFavoriteDao().getAllIds().toSet().ifEmpty { loadFavorites() }
    }

    suspend fun saveFavoritesAsync(ids: Set<String>) = withContext(Dispatchers.IO) {
        database.liveFavoriteDao().replaceAll(ids)
        saveFavorites(ids)
    }

    suspend fun loadFmFavoritesAsync(): Set<String> = withContext(Dispatchers.IO) {
        database.fmFavoriteDao().getAllIds().toSet().ifEmpty { loadFmFavorites() }
    }

    suspend fun saveFmFavoritesAsync(ids: Set<String>) = withContext(Dispatchers.IO) {
        database.fmFavoriteDao().replaceAll(ids)
        saveFmFavorites(ids)
    }

    suspend fun loadCachedLiveChannelsAsync(): List<LiveChannel> = withContext(Dispatchers.IO) {
        val entities = database.liveChannelDao().getAll()
        if (entities.isEmpty()) return@withContext loadCachedLiveChannels()
        entities.mapNotNull { e ->
            val routes = runCatching {
                val arr = JSONArray(e.routesJson)
                buildList {
                    for (i in 0 until arr.length()) {
                        val u = arr.optString(i, "")
                        if (u.isNotBlank()) add(u)
                    }
                }
            }.getOrDefault(emptyList())
            if (routes.isEmpty()) return@mapNotNull null
            val headers = runCatching {
                if (e.headersJson.isBlank()) emptyMap()
                else {
                    val obj = JSONObject(e.headersJson)
                    buildMap {
                        obj.keys().forEach { k -> put(k, obj.optString(k, "")) }
                    }
                }
            }.getOrDefault(emptyMap())
            LiveChannel(
                id = e.id,
                name = e.name,
                category = e.category,
                routes = routes,
                number = e.number,
                logoUrl = e.logoUrl,
                catchupType = e.catchupType,
                catchupSource = e.catchupSource,
                headers = headers
            )
        }
    }

    suspend fun saveCachedLiveChannelsAsync(channels: List<LiveChannel>) = withContext(Dispatchers.IO) {
        val entities = channels.map { c ->
            val routesArr = JSONArray().apply { c.routes.forEach { put(it) } }
            val headersJson = if (c.headers.isEmpty()) "" else JSONObject(c.headers).toString()
            LiveChannelEntity(
                id = c.id,
                name = c.name,
                pinyinInitials = PinyinUtils.toInitials(c.name),
                category = c.category,
                routesJson = routesArr.toString(),
                number = c.number,
                logoUrl = c.logoUrl,
                catchupType = c.catchupType,
                catchupSource = c.catchupSource,
                headersJson = headersJson
            )
        }
        database.liveChannelDao().replaceAll(entities)
        saveCachedLiveChannels(channels)
    }

    suspend fun loadVodHistoryAsync(): List<VodWatchRecord> = withContext(Dispatchers.IO) {
        val rows = database.vodWatchHistoryDao().getAll()
        if (rows.isEmpty()) return@withContext loadVodHistory()
        deduplicateVodHistory(
            rows.map { r ->
                VodWatchRecord(
                    itemId = r.itemId,
                    title = r.title,
                    siteId = r.siteId,
                    siteName = r.siteName,
                    posterUrl = r.posterUrl,
                    episodeIdx = r.episodeIdx,
                    episodeName = r.episodeName,
                    positionMs = r.positionMs,
                    durationMs = r.durationMs,
                    updatedAt = r.updatedAt
                )
            }
        )
    }

    suspend fun saveVodHistoryAsync(records: List<VodWatchRecord>) = withContext(Dispatchers.IO) {
        val deduped = deduplicateVodHistory(records)
        database.vodWatchHistoryDao().clearAll()
        if (deduped.isNotEmpty()) {
            database.vodWatchHistoryDao().insertAll(
                deduped.map { r ->
                    VodWatchRecordEntity(
                        itemId = r.itemId,
                        title = r.title,
                        siteId = r.siteId,
                        siteName = r.siteName,
                        posterUrl = r.posterUrl,
                        episodeIdx = r.episodeIdx,
                        episodeName = r.episodeName,
                        positionMs = r.positionMs,
                        durationMs = r.durationMs,
                        updatedAt = r.updatedAt
                    )
                }
            )
        }
    }

    suspend fun loadVodWatchMetaAsync(itemId: String): Triple<String, Long, String>? = withContext(Dispatchers.IO) {
        val row = database.vodWatchHistoryDao().get(itemId) ?: return@withContext null
        Triple(row.subtitleUrl, row.subtitleOffsetMs, row.audioTrackId)
    }

    suspend fun saveVodWatchMetaAsync(
        itemId: String,
        subtitleUrl: String? = null,
        subtitleOffsetMs: Long? = null,
        audioTrackId: String? = null
    ) = withContext(Dispatchers.IO) {
        val prev = database.vodWatchHistoryDao().get(itemId) ?: return@withContext
        database.vodWatchHistoryDao().upsert(
            prev.copy(
                subtitleUrl = subtitleUrl ?: prev.subtitleUrl,
                subtitleOffsetMs = subtitleOffsetMs ?: prev.subtitleOffsetMs,
                audioTrackId = audioTrackId ?: prev.audioTrackId
            )
        )
    }

    suspend fun clearVodHistoryAsync() = withContext(Dispatchers.IO) {
        database.vodWatchHistoryDao().clearAll()
        clearVodHistory()
    }

    suspend fun loadVodFavoritesAsync(): List<VodFavoriteRecord> = withContext(Dispatchers.IO) {
        val rows = database.vodFavoriteDao().getAll()
        if (rows.isEmpty()) return@withContext loadVodFavorites()
        deduplicateVodFavorites(
            rows.map { r ->
                VodFavoriteRecord(
                    itemId = r.itemId,
                    title = r.title,
                    siteId = r.siteId,
                    siteName = r.siteName,
                    posterUrl = r.posterUrl,
                    typeName = r.typeName,
                    year = r.year,
                    remarks = r.remarks,
                    savedAt = r.savedAt
                )
            }
        )
    }

    suspend fun saveVodFavoritesAsync(records: List<VodFavoriteRecord>) = withContext(Dispatchers.IO) {
        val deduped = deduplicateVodFavorites(records)
        database.vodFavoriteDao().clearAll()
        if (deduped.isNotEmpty()) {
            database.vodFavoriteDao().insertAll(
                deduped.map { r ->
                    VodFavoriteEntity(
                        itemId = r.itemId,
                        title = r.title,
                        siteId = r.siteId,
                        siteName = r.siteName,
                        posterUrl = r.posterUrl,
                        typeName = r.typeName,
                        year = r.year,
                        remarks = r.remarks,
                        savedAt = r.savedAt
                    )
                }
            )
        }
    }

    suspend fun clearVodFavoritesAsync() = withContext(Dispatchers.IO) {
        database.vodFavoriteDao().clearAll()
        clearVodFavorites()
    }

    suspend fun loadSearchHistoryAsync(): List<String> = withContext(Dispatchers.IO) {
        database.searchHistoryDao().getAll().ifEmpty { loadSearchHistory() }
    }

    suspend fun saveSearchHistoryAsync(keywords: List<String>) = withContext(Dispatchers.IO) {
        val clean = keywords.map { it.trim() }.filter { it.isNotEmpty() && !isUnsafeContent(it) }.distinct().take(12)
        database.searchHistoryDao().clearAll()
        if (clean.isNotEmpty()) {
            val baseTs = System.currentTimeMillis()
            database.searchHistoryDao().insertAll(
                clean.mapIndexed { idx, kw -> SearchHistoryEntity(kw, baseTs - idx) }
            )
        }
    }

    suspend fun clearSearchHistoryAsync() = withContext(Dispatchers.IO) {
        database.searchHistoryDao().clearAll()
        clearSearchHistory()
    }

    private suspend fun loadNiubihuConfig(force: Boolean = false): NiubihuConfig? = configMutex.withLock {
        val now = System.currentTimeMillis()
        val memo = configMemo
        val dedupeWindowMs = if (force) 4_000L else CONFIG_MEMO_TTL_MS
        if (memo != null && now - configMemoAt < dedupeWindowMs) {
            return@withLock memo
        }
        val startedAt = System.currentTimeMillis()
        val manifestRaw = fetchTextWithMirrorsRace(
            url = REMOTE_MANIFEST_URL,
            connectTimeoutMs = 4_500,
            readTimeoutMs = 8_000,
            maxBytes = 1024 * 1024,
            validator = { raw ->
                val root = runCatching { JSONObject(raw.trim()) }.getOrNull()
                root != null && parseManifestConfig(root) != null
            }
        )
        if (!manifestRaw.isNullOrBlank()) {
            val manifestRoot = runCatching { JSONObject(manifestRaw.trim()) }.getOrNull()
            val manifestConfig = manifestRoot?.let { parseManifestConfig(it) }
            if (manifestConfig != null &&
                manifestConfig.vodSites.isNotEmpty() &&
                manifestConfig.liveSources.isNotEmpty()
            ) {
                configMemo = manifestConfig
                configMemoAt = System.currentTimeMillis()
                val elapsed = System.currentTimeMillis() - startedAt
                TvDiagnostics.log(
                    "CONFIG",
                    "manifest.json fetched via GitHub proxy in ${elapsed}ms → ${manifestConfig.vodSites.size} VOD sites, ${manifestConfig.liveSources.size} live sources"
                )
                return@withLock manifestConfig
            }
        }
        val raw = fetchTextWithMirrorsRace(
            url = NIUBIHU_CONFIG_URL,
            connectTimeoutMs = 4_500,
            readTimeoutMs = 8_000,
            maxBytes = 2 * 1024 * 1024,
            validator = { candidate ->
                val cleaned = candidate.replace(Regex("(?m)^\\s*//.*$"), "").trim()
                val root = runCatching { JSONObject(cleaned) }.getOrNull()
                root != null && (root.optJSONArray("sites") != null || root.optJSONArray("lives") != null)
            }
        )
        if (raw.isNullOrBlank()) {
            TvDiagnostics.log("CONFIG", "Cloud manifest & 1.json mirror race failed — keeping cached sources")
            return@withLock memo
        }
        val cleaned = raw.replace(Regex("(?m)^\\s*//.*$"), "").trim()
        val root = runCatching { JSONObject(cleaned) }.getOrNull() ?: run {
            TvDiagnostics.log("CONFIG", "1.json is not valid JSON — keeping cached sources")
            return@withLock memo
        }
        val config = NiubihuConfig(
            vodSites = parseTvboxSites(root),
            liveSources = parseTvboxLives(root),
            fromCloudManifest = false
        )
        configMemo = config
        configMemoAt = System.currentTimeMillis()
        val elapsed = System.currentTimeMillis() - startedAt
        TvDiagnostics.log(
            "CONFIG",
            "1.json fallback fetched in ${elapsed}ms → ${config.vodSites.size} VOD sites, ${config.liveSources.size} live sources"
        )
        return@withLock config
    }

    private fun parseManifestConfig(root: JSONObject): NiubihuConfig? {
        val vodArr = root.optJSONArray("vodSites") ?: return null
        val liveArr = root.optJSONArray("liveSources") ?: return null
        val vodOut = mutableListOf<VodSite>()
        val seenVodHosts = HashSet<String>()
        for (i in 0 until vodArr.length()) {
            val o = vodArr.optJSONObject(i) ?: continue
            val api = normalizeVodApiUrl(o.optString("api", "")) ?: continue
            val name = o.optString("name", "").trim()
            val id = o.optString("id", "").trim()
            if (name.isBlank() || id.isBlank() || isUnsafeContent("$id $name $api")) continue
            val host = runCatching { URL(api).host.lowercase(Locale.US) }.getOrNull().orEmpty()
            if (host.isEmpty() || LOOPBACK_HOST_REGEX.containsMatchIn(host) || !seenVodHosts.add(host)) continue
            vodOut.add(
                VodSite(
                    id = id,
                    name = name,
                    api = api,
                    description = o.optString("description", "").ifBlank { "云端实测优选 · MacCMS v10" },
                    enabled = o.optBoolean("enabled", true),
                    builtin = o.optBoolean("builtin", true),
                    latencyMs = o.optInt("latencyMs", 0).coerceAtLeast(0)
                )
            )
        }
        val liveOut = mutableListOf<LiveSource>()
        val seenLiveIds = HashSet<String>()
        val seenLiveUrls = HashSet<String>()
        for (i in 0 until liveArr.length()) {
            val o = liveArr.optJSONObject(i) ?: continue
            val id = o.optString("id", "").trim()
            val name = o.optString("name", "").trim()
            val rawUrl = o.optString("url", "").trim()
            if (id.isBlank() || name.isBlank() || !rawUrl.startsWith("http")) continue
            val host = runCatching { URL(rawUrl).host.lowercase(Locale.US) }.getOrNull().orEmpty()
            if (host.isEmpty() || LOOPBACK_HOST_REGEX.containsMatchIn(host)) continue
            if (isUnsafeContent("$id $name $rawUrl") || isBloatedMvLiveSource(name, rawUrl)) continue
            val acceleratedUrl = normalizeGithubRawUrl(rawUrl)?.let { canonical ->
                val preferred = lastWinningGithubProxyPrefix ?: GITHUB_RAW_PROXY_PREFIXES.first()
                "$preferred$canonical"
            } ?: rawUrl
            if (!seenLiveIds.add(id) || !seenLiveUrls.add(rawUrl.lowercase(Locale.US))) continue
            liveOut.add(
                LiveSource(
                    id = id,
                    name = name,
                    url = acceleratedUrl,
                    description = o.optString("description", "").ifBlank { "GitHub 代理加速 · 云端实测优选直播源" },
                    enabled = o.optBoolean("enabled", true),
                    builtin = o.optBoolean("builtin", true),
                    latencyMs = o.optInt("latencyMs", 0).coerceAtLeast(0),
                    lastCount = o.optInt("channelCount", 0).coerceAtLeast(0),
                    userAgent = o.optString("userAgent", "").trim(),
                    logoTemplate = o.optString("logoTemplate", "").trim()
                )
            )
        }
        return if (vodOut.isNotEmpty() && liveOut.isNotEmpty()) {
            NiubihuConfig(vodSites = vodOut, liveSources = liveOut, fromCloudManifest = true)
        } else null
    }

    private suspend fun raceCandidateUrls(
        candidates: List<String>,
        connectTimeoutMs: Int,
        readTimeoutMs: Int,
        maxBytes: Int,
        extraHeaders: Map<String, String>,
        staggerDirectGithubOrigin: Boolean,
        validator: (String) -> Boolean
    ): String? {
        if (candidates.isEmpty()) return null
        if (candidates.size == 1) {
            val raw = runCatching {
                httpGetText(
                    urlStr = candidates[0],
                    timeoutMs = readTimeoutMs,
                    connectTimeoutMs = connectTimeoutMs,
                    maxBytes = maxBytes,
                    extraHeaders = extraHeaders
                )
            }.getOrNull()
            return if (!raw.isNullOrBlank() && validator(raw)) {
                rememberWinningGithubProxy(candidates[0])
                raw
            } else null
        }
        return withTimeoutOrNull(connectTimeoutMs + readTimeoutMs + 2_000L) {
            coroutineScope {
                val winner = CompletableDeferred<String?>()
                val jobs = candidates.map { candidate ->
                    launch(Dispatchers.IO) {
                        // Give GitHub acceleration proxies a brief head start over direct raw.githubusercontent.com
                        if (staggerDirectGithubOrigin && candidate.startsWith("https://raw.githubusercontent.com/")) {
                            kotlinx.coroutines.delay(350L)
                        }
                        val raw = runCatching {
                            httpGetText(
                                urlStr = candidate,
                                timeoutMs = readTimeoutMs,
                                connectTimeoutMs = connectTimeoutMs,
                                maxBytes = maxBytes,
                                extraHeaders = extraHeaders
                            )
                        }.getOrNull()
                        if (!raw.isNullOrBlank() && validator(raw)) {
                            rememberWinningGithubProxy(candidate)
                            val host = runCatching { URL(candidate).host }.getOrDefault(candidate)
                            if (winner.complete(raw)) {
                                TvDiagnostics.log("PROXY", "Mirror race won by $host")
                            }
                        }
                    }
                }
                launch {
                    jobs.forEach { it.join() }
                    winner.complete(null)
                }
                val result = winner.await()
                jobs.forEach { it.cancel() }
                result
            }
        }
    }

    private suspend fun fetchTextWithMirrorsRace(
        url: String,
        connectTimeoutMs: Int = 4_500,
        readTimeoutMs: Int = 8_000,
        maxBytes: Int = 2 * 1024 * 1024,
        extraHeaders: Map<String, String> = emptyMap(),
        validator: (String) -> Boolean = { it.isNotBlank() }
    ): String? {
        val candidates = buildGithubMirrors(url, preferredProxyPrefix = lastWinningGithubProxyPrefix)
        val primary = raceCandidateUrls(
            candidates = candidates,
            connectTimeoutMs = connectTimeoutMs,
            readTimeoutMs = readTimeoutMs,
            maxBytes = maxBytes,
            extraHeaders = extraHeaders,
            staggerDirectGithubOrigin = candidates.size > 1,
            validator = validator
        )
        if (!primary.isNullOrBlank()) return primary

        val fallbacks = buildGithubFallbackMirrors(url)
            .filterNot { it in candidates }
        if (fallbacks.isEmpty()) return null
        TvDiagnostics.log("PROXY", "Primary GitHub proxies missed; trying ${fallbacks.size} CDN fallback mirrors")
        return raceCandidateUrls(
            candidates = fallbacks,
            connectTimeoutMs = connectTimeoutMs,
            readTimeoutMs = readTimeoutMs,
            maxBytes = maxBytes,
            extraHeaders = extraHeaders,
            staggerDirectGithubOrigin = false,
            validator = validator
        )
    }

    private fun parseTvboxSites(root: JSONObject): List<VodSite> {
        return runCatching {
            val sitesArr = root.optJSONArray("sites") ?: return@runCatching CURATED_EXTRA_VOD_SITES
            val out = mutableListOf<VodSite>()
            val seenHosts = HashSet<String>()
            val seenRootHosts = HashSet<String>()
            CURATED_EXTRA_VOD_SITES.forEach { site ->
                val host = runCatching { URL(site.api).host.lowercase(Locale.US) }.getOrNull().orEmpty()
                val rootHost = canonicalVodRootHost(site.api)
                if (host.isNotEmpty() && seenHosts.add(host)) {
                    if (rootHost.isNotEmpty()) seenRootHosts.add(rootHost)
                    out.add(site)
                }
            }
            var hasSubocaiji = false
            for (i in 0 until sitesArr.length()) {
                val rawApi = sitesArr.optJSONObject(i)?.optString("api", "").orEmpty().lowercase(Locale.US)
                if (rawApi.contains("subocaiji.com")) {
                    hasSubocaiji = true
                    break
                }
            }
            for (i in 0 until sitesArr.length()) {
                val s = sitesArr.optJSONObject(i) ?: continue
                if (s.optInt("type", -1) != 1) continue
                val rawApi = s.optString("api", "").trim()
                val api = normalizeVodApiUrl(rawApi) ?: continue
                val rawName = s.optString("name", "").trim()
                val rawKey = s.optString("key", "").trim()
                if (isUnsafeContent("$rawName $rawKey $api")) continue
                val host = runCatching { URL(api).host.lowercase(Locale.US) }.getOrNull().orEmpty()
                if (host.isEmpty() || LOOPBACK_HOST_REGEX.containsMatchIn(host)) continue
                if (hasSubocaiji && host.contains("subocj.com")) continue
                val rootHost = canonicalVodRootHost(api)
                if (!seenHosts.add(host) || (rootHost.isNotEmpty() && !seenRootHosts.add(rootHost))) continue
                val catArr = s.optJSONArray("categories")
                val categories = buildList {
                    if (catArr != null) {
                        for (j in 0 until catArr.length()) {
                            val c = catArr.optString(j, "").trim()
                            if (c.isNotEmpty() && !isUnsafeContent(c)) add(c)
                        }
                    }
                }
                val displayName = cleanNiubihuSiteName(rawName.ifBlank { rawKey }, host)
                if (isUnsafeContent(displayName)) continue
                val id = "niubihu-${host.replace(Regex("[^a-z0-9]"), "-").take(28)}"
                out.add(
                    VodSite(
                        id = id,
                        name = displayName,
                        api = api,
                        description = "来自 niubihu1/tvbox 1.json · MacCMS v10 直连 m3u8",
                        enabled = true,
                        builtin = true,
                        categories = categories
                    )
                )
            }
            out
        }.getOrDefault(CURATED_EXTRA_VOD_SITES)
    }

    suspend fun probeAndRankVodSites(sites: List<VodSite>): List<VodSite> = withContext(Dispatchers.IO) {
        if (sites.isEmpty()) return@withContext emptyList()
        val startedAll = System.currentTimeMillis()
        val semaphore = Semaphore(16)
        val probed = coroutineScope {
            sites.map { site ->
                async {
                    semaphore.withPermit {
                        val sep = if (site.api.contains("?")) "&" else "?"
                        val startedAt = System.currentTimeMillis()
                        val ok = runCatching {
                            val text = httpGetText(
                                urlStr = "${site.api}${sep}ac=list&pg=1",
                                timeoutMs = 4_500,
                                connectTimeoutMs = 2_500,
                                maxBytes = 96 * 1024,
                                maxRedirects = 1
                            )
                            val obj = JSONObject(text.trim())
                            val valid = obj.has("list") || obj.has("class") || obj.optInt("code", 0) == 1
                            if (valid) {
                                val cats = parseCategoriesFromJson(obj)
                                if (cats.isNotEmpty()) {
                                    vodCategoriesMemo[site.id] = cats
                                }
                            }
                            valid
                        }.getOrDefault(false)
                        val elapsed = (System.currentTimeMillis() - startedAt).toInt().coerceAtLeast(1)
                        if (ok) site.copy(latencyMs = elapsed) else site.copy(latencyMs = 0)
                    }
                }
            }.awaitAll()
        }
        val alive = rankVodSitesByQuality(probed.filter { it.latencyMs > 0 })
        val backup = rankVodSitesByQuality(probed.filter { it.latencyMs <= 0 })
        TvDiagnostics.log(
            "PROBE",
            "VOD probe: ${alive.size}/${sites.size} alive in ${System.currentTimeMillis() - startedAll}ms"
        )
        return@withContext alive + backup
    }

    private fun parseCategoriesFromJson(root: JSONObject): List<VodCategory> {
        val arr = root.optJSONArray("class") ?: return emptyList()
        val out = mutableListOf<VodCategory>()
        for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            val id = o.optString("type_id", "").trim()
            val name = o.optString("type_name", "").trim()
            if (id.isNotEmpty() && name.isNotEmpty() && !isUnsafeContent(name)) {
                out.add(VodCategory(id = id, name = name))
            }
        }
        return out.take(14)
    }

    private fun parseTvboxLives(root: JSONObject): List<LiveSource> {
        return runCatching {
            val livesArr = root.optJSONArray("lives") ?: return@runCatching emptyList()
            val out = mutableListOf<LiveSource>()
            val seenIds = HashSet<String>()
            val seenUrls = HashSet<String>()
            for (i in 0 until livesArr.length()) {
                val o = livesArr.optJSONObject(i) ?: continue
                val rawName = o.optString("name", "").trim()
                val userAgent = o.optString("ua", "").trim()
                val logoTemplate = o.optString("logo", "").trim()
                val rawUrl = o.optString("url", "").trim()
                val inlineChannels = o.optJSONArray("channels")

                if (rawUrl.isBlank() && inlineChannels != null && inlineChannels.length() > 0) {
                    val cleanName = cleanLiveSourceName(rawName.ifBlank { "内置频道组" }, "inline-$i")
                    if (isUnsafeContent(cleanName)) continue
                    val id = "niubihu-live-inline-$i"
                    val inlineEntries = parseInlineLiveChannels(inlineChannels, cleanName)
                    if (inlineEntries.isEmpty() || !seenIds.add(id)) continue
                    inlineLiveChannelMap[id] = inlineEntries
                    out.add(
                        LiveSource(
                            id = id,
                            name = cleanName,
                            url = "inline://$id",
                            description = "来自 niubihu1/tvbox 1.json · 内置直播分组",
                            enabled = true,
                            builtin = true,
                            userAgent = userAgent,
                            logoTemplate = logoTemplate
                        )
                    )
                    continue
                }

                if (rawUrl.isBlank()) continue
                if (!rawUrl.startsWith("http://") && !rawUrl.startsWith("https://")) continue
                val host = runCatching { URL(rawUrl).host.lowercase(Locale.US) }.getOrNull().orEmpty()
                if (host.isEmpty() || LOOPBACK_HOST_REGEX.containsMatchIn(host)) continue
                val pathOnly = rawUrl.substringBefore("?").substringBefore("#").lowercase(Locale.US)
                if (pathOnly.endsWith(".html") || pathOnly.endsWith(".htm")) continue
                if (isUnsafeContent("$rawName $rawUrl")) continue
                if (isBloatedMvLiveSource(rawName, rawUrl)) continue
                val displayName = cleanLiveSourceName(rawName, host)
                if (isUnsafeContent(displayName) || isBloatedMvLiveSource(displayName, rawUrl)) continue
                val normUrl = rawUrl.lowercase(Locale.US)
                if (!seenUrls.add(normUrl)) continue
                val hostSlug = host.replace(Regex("[^a-z0-9]"), "-").trim('-').take(22)
                val pathSlug = runCatching { URL(rawUrl).path }
                    .getOrNull().orEmpty()
                    .substringAfterLast('/')
                    .substringBeforeLast('.')
                    .replace(Regex("[^a-z0-9]"), "-")
                    .trim('-')
                    .take(18)
                val id = buildString {
                    append("niubihu-live-")
                    append(hostSlug.ifBlank { "src" })
                    if (pathSlug.isNotEmpty()) {
                        append('-')
                        append(pathSlug)
                    } else {
                        append('-')
                        append(Integer.toHexString(normUrl.hashCode()))
                    }
                }
                if (!seenIds.add(id)) continue
                out.add(
                    LiveSource(
                        id = id,
                        name = displayName,
                        url = rawUrl,
                        description = "来自 niubihu1/tvbox 1.json · 直播线路",
                        enabled = true,
                        builtin = true,
                        userAgent = userAgent,
                        logoTemplate = logoTemplate
                    )
                )
            }
            out
        }.getOrDefault(emptyList())
    }

    private fun parseInlineLiveChannels(arr: JSONArray, groupName: String): List<ParsedLiveEntry> {
        val list = mutableListOf<ParsedLiveEntry>()
        for (i in 0 until arr.length()) {
            val ch = arr.optJSONObject(i) ?: continue
            val chName = ch.optString("name", "").trim()
            if (chName.isBlank() || isUnsafeContent(chName)) continue
            val urls = ch.optJSONArray("urls") ?: continue
            for (j in 0 until urls.length()) {
                val u = urls.optString(j, "").substringBefore("$").trim()
                if ((u.startsWith("http://") || u.startsWith("https://")) && !isUnsafeContent(u)) {
                    list.add(ParsedLiveEntry(chName, u, groupName))
                }
            }
        }
        return list
    }

    private fun cleanLiveSourceName(rawName: String, host: String): String {
        val cleaned = rawName
            .replace(Regex("\\[[^\\]]*]"), " ")
            .replace(Regex("\\([^)]*\\)"), " ")
            .replace(Regex("[┃丨•|·❤]"), " ")
            .replace(Regex("[\\uD83C-\\uDBFF\\uDC00-\\uDFFF\\u2600-\\u27BF\\uFE0F]"), "")
            .replace(Regex("\\s+"), " ")
            .trim()
        return if (cleaned.length >= 2) cleaned.take(18) else host.removePrefix("www.")
    }

    private fun normalizeVodApiUrl(raw: String): String? {
        val s = raw.trim()
        if (!s.startsWith("http://") && !s.startsWith("https://")) return null
        if (s.contains("/at/xml", ignoreCase = true)) return null
        val base = s.substringBefore("?").substringBefore("#")
            .replace(Regex("([^:])/{2,}"), "$1/")
            .trimEnd('/')
        if (base.isEmpty()) return null
        return if (base.endsWith(".php") || base.endsWith(".html") || base.endsWith(".json")) base else "$base/"
    }

    private fun cleanNiubihuSiteName(rawName: String, host: String): String {
        val cleaned = rawName
            .replace(Regex("\\[[^\\]]*]"), " ")
            .replace(Regex("\\([^)]*\\)"), " ")
            .replace(Regex("[┃丨•|❤]"), " ")
            .replace(Regex("[\\uD83C-\\uDBFF\\uDC00-\\uDFFF\\u2600-\\u27BF\\uFE0F]"), "")
            .replace("采集", "")
            .replace(Regex("\\s+"), " ")
            .trim()
        return if (cleaned.length >= 2) cleaned.take(14) else host.removePrefix("www.").removePrefix("api.").removePrefix("cj.").substringBefore(".")
    }

    private data class ParsedLiveEntry(
        val name: String,
        val url: String,
        val category: String,
        val logoUrl: String = "",
        val catchupType: String = "",
        val catchupSource: String = "",
        val headers: Map<String, String> = emptyMap()
    )

    private data class LiveSyncResult(
        val source: LiveSource,
        val entries: List<ParsedLiveEntry>,
        val latencyMs: Int
    )

    suspend fun syncLiveSources(sources: List<LiveSource>): Pair<List<LiveChannel>, List<LiveSource>> =
        withContext(Dispatchers.IO) {
            val cleanSources = sources.filterNot { isBloatedMvLiveSource(it.name, it.url) }
            val activeSources = cleanSources.filter { it.enabled }
            val results = coroutineScope {
                activeSources.map { src ->
                    async {
                        val startedAt = System.currentTimeMillis()
                        val entries = withTimeoutOrNull(16_000L) {
                            fetchAndParseLiveSource(src)
                        }.orEmpty()
                        val elapsed = (System.currentTimeMillis() - startedAt).toInt().coerceAtLeast(1)
                        TvDiagnostics.log("SYNC", "${src.name}: ${entries.size} streams (${elapsed}ms)")
                        LiveSyncResult(src, entries, if (entries.isNotEmpty()) elapsed else 0)
                    }
                }.awaitAll()
            }

            val updatedSources = cleanSources.map { src ->
                val matched = results.find { it.source.id == src.id }
                if (matched != null) {
                    src.copy(
                        lastCount = matched.entries.size,
                        lastOk = matched.entries.isNotEmpty(),
                        latencyMs = matched.latencyMs
                    )
                } else src
            }.sortedBy { liveSourcePriority(it) }

            val orderedResults = results
                .filter { it.entries.isNotEmpty() }
                .sortedWith(
                    compareBy<LiveSyncResult>({ liveSourcePriority(it.source) }, { it.latencyMs })
                )

            val merged = LinkedHashMap<String, Pair<String, LinkedHashSet<String>>>()
            val displayNames = LinkedHashMap<String, String>()
            val catchupMeta = LinkedHashMap<String, Pair<String, String>>()
            val channelHeaders = LinkedHashMap<String, MutableMap<String, String>>()
            val channelLogos = LinkedHashMap<String, String>()

            for (res in orderedResults) {
                for (entry in res.entries) {
                    val cleanName = cleanChannelName(entry.name)
                    if (cleanName.isBlank() || entry.url.isBlank()) continue
                    val key = normalizeChannelKey(cleanName)
                    val category = classifyCategory(cleanName, entry.category)
                    val existing = merged[key]
                    if (existing == null) {
                        displayNames[key] = cleanName
                        merged[key] = category to linkedSetOf(entry.url)
                    } else {
                        if (existing.second.size < 10) {
                            existing.second.add(entry.url)
                        }
                    }
                    if (entry.catchupSource.isNotBlank() && key !in catchupMeta) {
                        catchupMeta[key] = entry.catchupType to entry.catchupSource
                    }
                    if (entry.headers.isNotEmpty()) {
                        channelHeaders.getOrPut(key) { LinkedHashMap() }.putAll(entry.headers)
                    }
                    if (entry.logoUrl.isNotBlank() && key !in channelLogos) {
                        channelLogos[key] = entry.logoUrl
                    }
                }
            }

            val sortedKeys = merged.keys.sortedWith(
                compareBy<String>(
                    {
                        val cat = merged[it]?.first ?: "综合频道"
                        val idx = CATEGORY_ORDER.indexOf(cat)
                        if (idx >= 0) idx else 99
                    },
                    { cctvSortOrder(displayNames[it] ?: "") },
                    { displayNames[it] ?: "" }
                )
            )

            val channels = sortedKeys.mapIndexed { idx, key ->
                val (cat, urls) = merged[key]!!
                val display = displayNames[key] ?: key
                val cu = catchupMeta[key]
                LiveChannel(
                    id = key,
                    name = display,
                    category = cat,
                    routes = urls.toList(),
                    number = idx + 1,
                    logoUrl = channelLogos[key].orEmpty(),
                    catchupType = cu?.first.orEmpty(),
                    catchupSource = cu?.second.orEmpty(),
                    headers = channelHeaders[key]?.toMap() ?: emptyMap()
                )
            }
            TvDiagnostics.log("SYNC", "Merged ${channels.size} unique live channels from 1.json lives[]")
            channels to updatedSources
        }

    private suspend fun fetchAndParseLiveSource(src: LiveSource): List<ParsedLiveEntry> {
        if (src.url.startsWith("inline://")) {
            return inlineLiveChannelMap[src.id].orEmpty()
        }
        val headers = if (src.userAgent.isNotBlank()) mapOf("User-Agent" to src.userAgent) else emptyMap()
        val text = fetchTextWithMirrorsRace(
            url = src.url,
            connectTimeoutMs = 4_500,
            readTimeoutMs = 8_000,
            maxBytes = 4 * 1024 * 1024,
            extraHeaders = headers,
            validator = { raw -> parsePlaylist(raw).isNotEmpty() }
        )
        if (!text.isNullOrBlank()) {
            val parsed = parsePlaylist(text)
            if (parsed.isNotEmpty()) return parsed
        }
        return emptyList()
    }

    private fun parsePlaylist(raw: String, maxEntries: Int = 2_500): List<ParsedLiveEntry> {
        val result = ArrayList<ParsedLiveEntry>(256)
        val lines = raw.replace("\r", "").split("\n")
        if (raw.contains("#EXTINF", ignoreCase = true)) {
            var pendingName = ""
            var pendingGroup = ""
            var pendingLogo = ""
            var pendingCatchupType = ""
            var pendingCatchupSource = ""
            val pendingHeaders = LinkedHashMap<String, String>()
            val groupRegex = Regex("""group-title="([^"]*)"""", RegexOption.IGNORE_CASE)
            val logoRegex = Regex("""tvg-logo="([^"]*)"""", RegexOption.IGNORE_CASE)
            val catchupRegex = Regex("""catchup="([^"]*)"""", RegexOption.IGNORE_CASE)
            val catchupSourceRegex = Regex("""catchup-source="([^"]*)"""", RegexOption.IGNORE_CASE)
            for (line in lines) {
                if (result.size >= maxEntries) break
                val trimmed = line.trim()
                if (trimmed.isEmpty()) continue
                if (trimmed.startsWith("#EXTINF", ignoreCase = true)) {
                    pendingGroup = groupRegex.find(trimmed)?.groupValues?.getOrNull(1)?.trim() ?: ""
                    pendingLogo = logoRegex.find(trimmed)?.groupValues?.getOrNull(1)?.trim() ?: ""
                    pendingCatchupType = catchupRegex.find(trimmed)?.groupValues?.getOrNull(1)?.trim() ?: ""
                    pendingCatchupSource = catchupSourceRegex.find(trimmed)?.groupValues?.getOrNull(1)?.trim() ?: ""
                    pendingName = trimmed.substringAfterLast(",", "").trim()
                    pendingHeaders.clear()
                } else if (trimmed.startsWith("#EXTVLCOPT:", ignoreCase = true)) {
                    val opt = trimmed.substringAfter(':').trim()
                    when {
                        opt.startsWith("http-user-agent=", ignoreCase = true) ->
                            pendingHeaders["User-Agent"] = opt.substringAfter('=').trim()
                        opt.startsWith("http-referrer=", ignoreCase = true) ->
                            pendingHeaders["Referer"] = opt.substringAfter('=').trim()
                        opt.startsWith("http-origin=", ignoreCase = true) ->
                            pendingHeaders["Origin"] = opt.substringAfter('=').trim()
                    }
                } else if (!trimmed.startsWith("#") &&
                    (trimmed.startsWith("http://") ||
                        trimmed.startsWith("https://") ||
                        trimmed.startsWith("rtsp://") ||
                        trimmed.startsWith("rtp://") ||
                        trimmed.startsWith("udp://"))
                ) {
                    val streamUrl = trimmed.substringBefore("$").trim()
                    val lowerUrl = streamUrl.lowercase(Locale.US)
                    if (pendingName.isNotEmpty() && streamUrl.isNotEmpty() &&
                        !pendingGroup.contains("更新时间") &&
                        !pendingName.contains("更新时间") &&
                        !isUnsafeContent(pendingName) && !isUnsafeContent(pendingGroup) &&
                        !lowerUrl.endsWith(".html") &&
                        !lowerUrl.endsWith(".htm") &&
                        !lowerUrl.endsWith(".mkv") &&
                        !lowerUrl.endsWith(".mp3") &&
                        !lowerUrl.contains("/songs/")
                    ) {
                        result.add(
                            ParsedLiveEntry(
                                name = pendingName,
                                url = streamUrl,
                                category = pendingGroup,
                                logoUrl = pendingLogo,
                                catchupType = pendingCatchupType,
                                catchupSource = pendingCatchupSource,
                                headers = pendingHeaders.toMap()
                            )
                        )
                    }
                    pendingName = ""
                    pendingLogo = ""
                    pendingCatchupType = ""
                    pendingCatchupSource = ""
                    pendingHeaders.clear()
                }
            }
        } else {
            var currentGroup = ""
            for (line in lines) {
                if (result.size >= maxEntries) break
                val trimmed = line.trim()
                if (trimmed.isEmpty() || trimmed.startsWith("#")) continue
                if (trimmed.endsWith(",#genre#", ignoreCase = true)) {
                    currentGroup = trimmed.substringBefore(",#genre#").trim()
                    continue
                }
                if (currentGroup.contains("更新时间")) continue
                val comma = trimmed.indexOf(',')
                if (comma > 0) {
                    val name = trimmed.substring(0, comma).trim()
                    if (name.contains("更新时间") || isUnsafeContent(name) || isUnsafeContent(currentGroup)) continue
                    val urlsPart = trimmed.substring(comma + 1).trim()
                    for (single in urlsPart.split("#")) {
                        if (result.size >= maxEntries) break
                        val u = single.substringBefore("$").trim()
                        val lowerUrl = u.lowercase(Locale.US)
                        if ((u.startsWith("http://") || u.startsWith("https://")) &&
                            !lowerUrl.endsWith(".html") &&
                            !lowerUrl.endsWith(".htm") &&
                            !lowerUrl.endsWith(".mkv") &&
                            !lowerUrl.endsWith(".mp3") &&
                            !lowerUrl.contains("/songs/")
                        ) {
                            result.add(ParsedLiveEntry(name, u, currentGroup))
                        }
                    }
                }
            }
        }
        return result
    }

    private fun cleanChannelName(raw: String): String {
        return raw
            .replace(Regex("""\[[^\]]*\]"""), "")
            .replace(Regex("""【[^】]*】"""), "")
            .replace(Regex("""\s+(HD|FHD|4K|UHD|蓝光|超清|高清|流畅)$""", RegexOption.IGNORE_CASE), "")
            .trim()
    }

    private fun normalizeChannelKey(name: String): String {
        val upper = name.uppercase(Locale.US)
            .replace(" ", "")
            .replace("-", "")
            .replace("_", "")
        if (upper.startsWith("CCTV4K")) return "cctv4k"
        if (upper.startsWith("CCTV8K")) return "cctv8k"
        val cctvMatch = Regex("""^CCTV(\d{1,2}\+?).*$""").find(upper)
        if (cctvMatch != null) return "cctv${cctvMatch.groupValues[1]}"
        return upper
    }

    private fun cctvSortOrder(name: String): Int {
        val upper = name.uppercase(Locale.US)
        if (upper.contains("4K")) return 0
        if (upper.contains("8K")) return -1
        val m = Regex("""CCTV[-\s]?(\d{1,2})""", RegexOption.IGNORE_CASE).find(name)
        return m?.groupValues?.getOrNull(1)?.toIntOrNull() ?: 999
    }

    private fun classifyCategory(name: String, rawGroup: String): String {
        val combo = "$name $rawGroup".lowercase(Locale.US)
        return when {
            combo.contains("精选直播") -> "精选直播"
            combo.contains("4k") || combo.contains("8k") || combo.contains("央视频超清") -> "央视频超清"
            combo.contains("cctv") || combo.contains("央视") || combo.contains("cgtn") -> "央视"
            combo.contains("卫视") -> "卫视"
            combo.contains("少儿") || combo.contains("动漫") || combo.contains("卡通") -> "少儿"
            combo.contains("教育") || combo.contains("cetv") -> "教育"
            combo.contains("地方") || combo.contains("省") || combo.contains("市") -> "地方台"
            combo.contains("香港") || combo.contains("台湾") || combo.contains("澳门") || combo.contains("凤凰") || combo.contains("翡翠") || combo.contains("tvb") || combo.contains("港澳") -> "港澳台"
            combo.contains("电影") || combo.contains("影视") || combo.contains("剧场") || combo.contains("影院") -> "影视剧场"
            combo.contains("体育") || combo.contains("足球") || combo.contains("篮球") || combo.contains("nba") -> "体育竞技"
            combo.contains("新闻") || combo.contains("资讯") -> "新闻资讯"
            else -> "综合频道"
        }
    }

    // -------------------------------------------------------------------------
    // 2. TVBox MacCMS v10 VOD List (With Categories + Infinite Scroll Pagination)
    // -------------------------------------------------------------------------

    suspend fun fetchVodList(
        site: VodSite,
        page: Int = 1,
        typeId: String = ""
    ): VodPageResult = withContext(Dispatchers.IO) {
        val cacheKey = "${site.id}|$typeId|$page"
        val now = System.currentTimeMillis()
        val cached = vodPageMemo[cacheKey]
        if (cached != null && now - cached.cachedAtMs < 3 * 60_000L && cached.result.items.isNotEmpty()) {
            val cats = cached.result.categories.ifEmpty { vodCategoriesMemo[site.id].orEmpty() }
            return@withContext cached.result.copy(categories = cats)
        }
        val sep = if (site.api.contains("?")) "&" else "?"
        val typeParam = if (typeId.isNotBlank()) "&t=${URLEncoder.encode(typeId, "UTF-8")}" else ""
        val detailUrl = "${site.api}${sep}ac=detail&pg=$page$typeParam"
        val memoCats = if (page == 1 && typeId.isBlank()) vodCategoriesMemo[site.id] else null
        val result = if (page == 1 && typeId.isBlank() && memoCats == null) {
            coroutineScope {
                val catsDeferred = async { fetchVodCategories(site) }
                val resDeferred = async { parseVodPageResponse(site, detailUrl, page) }
                val cats = catsDeferred.await()
                if (cats.isNotEmpty()) {
                    vodCategoriesMemo[site.id] = cats
                }
                resDeferred.await().copy(categories = cats)
            }
        } else {
            val res = parseVodPageResponse(site, detailUrl, page)
            res.copy(categories = memoCats.orEmpty())
        }
        if (result.items.isNotEmpty()) {
            if (vodPageMemo.size > 40) vodPageMemo.clear()
            vodPageMemo[cacheKey] = CachedVodPage(result, now)
        }
        result
    }

    private fun fetchVodCategories(site: VodSite): List<VodCategory> {
        return runCatching {
            val sep = if (site.api.contains("?")) "&" else "?"
            val text = httpGetText(
                urlStr = "${site.api}${sep}ac=list&pg=1",
                timeoutMs = 3_500,
                connectTimeoutMs = 2_000,
                maxBytes = 256 * 1024,
                maxRedirects = 2
            )
            parseCategoriesFromJson(JSONObject(text))
        }.getOrDefault(emptyList())
    }

    suspend fun searchVod(sites: List<VodSite>, keyword: String, page: Int = 1): VodPageResult =
        withContext(Dispatchers.IO) {
            val ranked = rankSitesByHealth(sites.filter { it.enabled }).take(12)
            val allItems = mutableListOf<VodItem>()
            var maxPageCount = page
            searchVodStreaming(ranked, keyword, page).collect { batch ->
                allItems.addAll(batch.items)
                if (batch.pageCount > maxPageCount) maxPageCount = batch.pageCount
            }
            VodPageResult(items = allItems, page = page, pageCount = maxPageCount)
        }

    fun searchVodStreaming(sites: List<VodSite>, keyword: String, page: Int = 1): Flow<VodPageResult> =
        channelFlow {
            val q = URLEncoder.encode(keyword.trim(), "UTF-8")
            val ranked = rankSitesByHealth(sites.filter { it.enabled }).take(14)
            if (ranked.isEmpty()) return@channelFlow

            val tier1 = ranked.take(5)
            val tier2 = ranked.drop(5)
            val healthDao = database.vodSiteHealthDao()

            suspend fun querySite(site: VodSite) {
                val t0 = System.currentTimeMillis()
                val sep = if (site.api.contains("?")) "&" else "?"
                val res = parseVodPageResponse(site, "${site.api}${sep}ac=detail&wd=$q&pg=$page", page)
                val elapsed = (System.currentTimeMillis() - t0).toInt().coerceAtLeast(1)
                val ok = res.items.isNotEmpty()
                runCatching {
                    val prev = healthDao.get(site.id)
                    val prevAvg = prev?.avgLatencyMs ?: elapsed
                    val newAvg = if (prev == null) elapsed else (prevAvg * 2 + elapsed) / 3
                    healthDao.upsert(
                        VodSiteHealthEntity(
                            siteId = site.id,
                            avgLatencyMs = newAvg,
                            successCount = (prev?.successCount ?: 0) + if (ok) 1 else 0,
                            failCount = (prev?.failCount ?: 0) + if (ok) 0 else 1,
                            lastCheckedAtMs = System.currentTimeMillis()
                        )
                    )
                }
                val filtered = res.items.filter { matchesVodSearchQuery(it, keyword) }
                if (filtered.isNotEmpty()) {
                    send(VodPageResult(items = filtered, page = res.page, pageCount = res.pageCount))
                }
            }

            withContext(Dispatchers.IO) {
                coroutineScope {
                    tier1.map { site -> async { querySite(site) } }.awaitAll()
                }
                if (tier2.isNotEmpty()) {
                    coroutineScope {
                        tier2.map { site -> async { querySite(site) } }.awaitAll()
                    }
                }
            }
        }

    private suspend fun rankSitesByHealth(sites: List<VodSite>): List<VodSite> {
        val healthMap = runCatching {
            database.vodSiteHealthDao().getAll().associateBy { it.siteId }
        }.getOrDefault(emptyMap())
        if (healthMap.isEmpty()) return sites
        return sites.sortedBy { s ->
            val h = healthMap[s.id]
            val failPenalty = ((h?.failCount ?: 0) - (h?.successCount ?: 0)).coerceAtLeast(0) * 600
            val baseLatency = h?.avgLatencyMs?.takeIf { it > 0 } ?: s.latencyMs.takeIf { it > 0 } ?: 1200
            baseLatency + failPenalty
        }
    }

    private fun parseVodPageResponse(site: VodSite, url: String, requestedPage: Int): VodPageResult {
        return runCatching {
            val text = httpGetText(
                urlStr = url,
                timeoutMs = 5_500,
                connectTimeoutMs = 3_000,
                maxBytes = 2 * 1024 * 1024,
                maxRedirects = 2
            )
            val root = JSONObject(text)
            val page = root.optString("page", requestedPage.toString()).toIntOrNull() ?: requestedPage
            val pageCount = root.optString("pagecount", page.toString()).toIntOrNull() ?: page
            val arr = root.optJSONArray("list") ?: return@runCatching VodPageResult(emptyList(), emptyList(), page, pageCount)
            val items = mutableListOf<VodItem>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val title = o.optString("vod_name", "").trim()
                val typeName = o.optString("type_name", "").trim()
                if (title.isEmpty() || isUnsafeContent(title) || isUnsafeContent(typeName)) continue
                val episodes = parseVodPlayUrl(o.optString("vod_play_from", ""), o.optString("vod_play_url", ""))
                if (episodes.isEmpty()) continue
                items.add(
                    VodItem(
                        id = "${site.id}_${o.optString("vod_id", i.toString())}",
                        title = title,
                        siteId = site.id,
                        siteName = site.name,
                        posterUrl = o.optString("vod_pic", "").trim(),
                        remarks = o.optString("vod_remarks", "").trim(),
                        year = o.optString("vod_year", "").trim(),
                        area = o.optString("vod_area", "").trim(),
                        typeName = typeName,
                        actors = o.optString("vod_actor", "").trim(),
                        summary = o.optString("vod_content", "")
                            .replace(Regex("<[^>]*>"), "")
                            .trim(),
                        episodes = episodes
                    )
                )
            }
            VodPageResult(items = items, page = page, pageCount = pageCount.coerceAtLeast(page))
        }.onFailure { err ->
            TvDiagnostics.log("VOD_ERR", "${site.name} fetch failed: ${err.javaClass.simpleName}: ${err.message}")
        }.getOrDefault(VodPageResult(emptyList(), emptyList(), requestedPage, requestedPage))
    }

    private fun parseVodPlayUrl(playFrom: String, playUrl: String): List<VodEpisode> {
        if (playUrl.isBlank()) return emptyList()
        val fromGroups = playFrom.split("$$$")
        val urlGroups = playUrl.split("$$$")
        var bestGroupIdx = 0
        for (i in urlGroups.indices) {
            val fromLower = fromGroups.getOrNull(i)?.lowercase(Locale.US) ?: ""
            if (fromLower.contains("m3u8") || urlGroups[i].contains(".m3u8", ignoreCase = true)) {
                bestGroupIdx = i
                break
            }
        }
        val chosen = urlGroups.getOrNull(bestGroupIdx) ?: return emptyList()
        return chosen.split("#").mapNotNull { entry ->
            val trimmed = entry.trim()
            if (trimmed.isEmpty()) return@mapNotNull null
            val parts = trimmed.split("$", limit = 2)
            val epName = if (parts.size == 2) parts[0].trim() else "正片"
            val epUrl = if (parts.size == 2) parts[1].trim() else parts[0].trim()
            if (epUrl.startsWith("http://") || epUrl.startsWith("https://")) {
                VodEpisode(epName.ifEmpty { "播放" }, epUrl)
            } else null
        }
    }

    private fun parseDoubanSubjects(
        raw: String,
        typeName: String,
        defaultRemark: String
    ): List<VodItem> {
        val arr = runCatching { JSONObject(raw).optJSONArray("subjects") }.getOrNull() ?: return emptyList()
        val out = mutableListOf<VodItem>()
        for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            val sid = o.optString("id", "").trim()
            val title = decodeHtmlEntities(o.optString("title", ""))
                .replace(Regex("[\\u200E\\u200F\\u202A-\\u202E]"), "")
                .trim()
            if (sid.isEmpty() || title.isEmpty() || isUnsafeContent(title)) continue
            val cover = o.optString("cover", "").trim()
            val rate = o.optString("rate", "").trim()
            val epInfo = o.optString("episodes_info", "").trim()
            out.add(
                VodItem(
                    id = "douban_$sid",
                    title = title,
                    siteId = "douban_hot",
                    siteName = "豆瓣热播",
                    posterUrl = cover,
                    remarks = epInfo.ifBlank { defaultRemark },
                    year = "",
                    area = "",
                    typeName = typeName,
                    actors = "",
                    summary = "",
                    episodes = emptyList(),
                    rating = rate,
                    doubanId = sid
                )
            )
        }
        return out
    }

    suspend fun fetchDoubanHotShelves(): List<DoubanHotShelf> = withContext(Dispatchers.IO) {
        val headers = mapOf("Referer" to "https://movie.douban.com/")
        val sem = Semaphore(4)

        suspend fun fetchTag(
            type: String,
            tag: String,
            limit: Int,
            typeName: String,
            defaultRemark: String
        ): List<VodItem> = sem.withPermit {
            val encodedTag = URLEncoder.encode(tag, "UTF-8")
            val url = "https://movie.douban.com/j/search_subjects?type=$type&tag=$encodedTag&sort=recommend&page_limit=$limit&page_start=0"
            runCatching {
                val raw = httpGetText(url, timeoutMs = 5500, maxBytes = 512 * 1024, extraHeaders = headers)
                parseDoubanSubjects(raw, typeName = typeName, defaultRemark = defaultRemark)
            }.onFailure { err ->
                if (err is CancellationException) throw err
                TvDiagnostics.log("DOUBAN", "$type/$tag hot failed: ${err.message}")
            }.getOrDefault(emptyList())
        }

        return@withContext coroutineScope {
            val dMovieHot = async { fetchTag("movie", "热门", 16, "电影", "热播电影") }
            val dTvCn = async { fetchTag("tv", "国产剧", 16, "国产剧", "热播国产剧") }
            val dTvUs = async { fetchTag("tv", "美剧", 16, "美剧", "热门美剧") }
            val dTvUk = async { fetchTag("tv", "英剧", 16, "英剧", "精选英剧") }
            val dTvKr = async { fetchTag("tv", "韩剧", 10, "日韩剧", "热门韩剧") }
            val dTvJp = async { fetchTag("tv", "日剧", 10, "日韩剧", "口碑日剧") }
            val dVariety = async { fetchTag("tv", "综艺", 16, "综艺", "热门综艺") }
            val dAnime = async { fetchTag("tv", "日本动画", 16, "动漫", "热门动漫") }
            val dDoc = async { fetchTag("tv", "纪录片", 16, "纪录片", "高分纪录片") }
            val dMovieTop = async { fetchTag("movie", "豆瓣高分", 16, "高分电影", "豆瓣高分") }

            val tvKr = dTvKr.await()
            val tvJp = dTvJp.await()
            val krJpMerged = mutableListOf<VodItem>()
            val krJpSeen = HashSet<String>()
            val krJpMax = maxOf(tvKr.size, tvJp.size)
            for (i in 0 until krJpMax) {
                listOfNotNull(tvKr.getOrNull(i), tvJp.getOrNull(i)).forEach { item ->
                    val key = normalizeVodTitle(item.title)
                    if (key.isNotEmpty() && krJpSeen.add(key)) {
                        krJpMerged.add(item)
                    }
                }
            }

            listOf(
                DoubanHotShelf("movie_hot", "热播电影", "豆瓣近期热映", 0xFFF59E0B, dMovieHot.await()),
                DoubanHotShelf("tv_cn", "热播国产剧", "热门华语好剧", 0xFF38BDF8, dTvCn.await()),
                DoubanHotShelf("tv_us", "高分美剧", "欧美高能剧集", 0xFF818CF8, dTvUs.await()),
                DoubanHotShelf("tv_uk", "精选英剧", "英伦品质剧作", 0xFFA78BFA, dTvUk.await()),
                DoubanHotShelf("tv_kr_jp", "日韩热剧", "人气韩剧 · 口碑日剧", 0xFFF472B6, krJpMerged),
                DoubanHotShelf("variety", "热门综艺", "爆款真人秀与晚会", 0xFF34D399, dVariety.await()),
                DoubanHotShelf("anime", "热门动漫", "高分番剧推荐", 0xFFFB7185, dAnime.await()),
                DoubanHotShelf("doc", "豆瓣纪录片", "口碑高分纪实", 0xFF2DD4BF, dDoc.await()),
                DoubanHotShelf("movie_top", "豆瓣高分电影", "影迷精选必看", 0xFFFBBF24, dMovieTop.await())
            ).filter { it.items.isNotEmpty() }
        }
    }

    suspend fun fetchDoubanHotItems(): List<VodItem> {
        val shelves = fetchDoubanHotShelves()
        val merged = mutableListOf<VodItem>()
        val seenKeys = HashSet<String>()
        shelves.forEach { shelf ->
            shelf.items.forEach { item ->
                val key = normalizeVodTitle(item.title)
                if (key.isNotEmpty() && seenKeys.add(key)) {
                    merged.add(item)
                }
            }
        }
        return merged
    }

    suspend fun fetchDoubanSubjectDetail(doubanId: String): DoubanSubjectMeta? = withContext(Dispatchers.IO) {
        val cleanId = doubanId.trim()
        if (cleanId.isEmpty()) return@withContext null
        val url = "https://movie.douban.com/j/subject_abstract?subject_id=${URLEncoder.encode(cleanId, "UTF-8")}"
        val headers = mapOf("Referer" to "https://movie.douban.com/")
        runCatching {
            val raw = httpGetText(url, timeoutMs = 5000, maxBytes = 256 * 1024, extraHeaders = headers).trim()
            val subj = JSONObject(raw).optJSONObject("subject") ?: return@runCatching null
            fun joinArray(key: String, maxCount: Int, sep: String): String {
                val arr = subj.optJSONArray(key) ?: return ""
                val list = mutableListOf<String>()
                for (i in 0 until minOf(arr.length(), maxCount)) {
                    val v = arr.optString(i, "").trim()
                    if (v.isNotEmpty() && !isUnsafeContent(v)) list.add(v)
                }
                return list.joinToString(sep)
            }
            val commentObj = subj.optJSONObject("short_comment")
            val commentContent = commentObj?.optString("content", "")?.trim().orEmpty()
                .let { if (isUnsafeContent(it)) "" else it }
            DoubanSubjectMeta(
                directors = joinArray("directors", 3, " / "),
                actors = joinArray("actors", 6, " / "),
                year = subj.optString("release_year", "").trim(),
                area = subj.optString("region", "").trim(),
                types = joinArray("types", 3, " · "),
                rating = subj.optString("rate", "").trim(),
                duration = subj.optString("duration", "").trim(),
                episodesCount = subj.optString("episodes_count", "").trim(),
                shortComment = commentContent
            )
        }.onFailure { err ->
            if (err is CancellationException) throw err
            TvDiagnostics.log("DOUBAN", "subject_abstract failed ($cleanId): ${err.message}")
        }.getOrNull()
    }

    // -------------------------------------------------------------------------
    // 3. Popular Chinese FM Radio Online Discovery (Curated Builtin + Radio Browser CN/HK)
    // -------------------------------------------------------------------------

    private fun decodeHtmlEntities(raw: String): String = raw
        .replace("&amp;", "&")
        .replace("&quot;", "\"")
        .replace("&#39;", "'")
        .replace("&lt;", "<")
        .replace("&gt;", ">")
        .trim()

    suspend fun searchOnlineChineseFmStations(keyword: String): List<FmStation> = withContext(Dispatchers.IO) {
        val clean = keyword.trim()
        if (clean.isEmpty() || isUnsafeContent(clean)) return@withContext emptyList()
        val encoded = URLEncoder.encode(clean, "UTF-8")
        val endpoints = listOf(
            "https://de1.api.radio-browser.info/json/stations/search?name=$encoded&countrycode=CN&limit=18&order=clickcount&reverse=true&hidebroken=true",
            "https://de1.api.radio-browser.info/json/stations/search?name=$encoded&countrycode=HK&limit=8&order=clickcount&reverse=true&hidebroken=true"
        )
        val builtinUrls = BUILTIN_FM_STATIONS.flatMap { it.allRoutes }.toHashSet()
        val seenUrls = HashSet<String>(builtinUrls)
        val out = mutableListOf<FmStation>()

        for (ep in endpoints) {
            val arr = runCatching {
                JSONArray(httpGetText(ep, timeoutMs = 6500, maxBytes = 512 * 1024).trim())
            }.onFailure { err ->
                if (err is CancellationException) throw err
                TvDiagnostics.log("FM", "RadioBrowser search failed: ${err.message}")
            }.getOrNull() ?: continue

            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val streamUrl = o.optString("url_resolved", "").trim()
                    .ifBlank { o.optString("url", "").trim() }
                if (!streamUrl.startsWith("http://") && !streamUrl.startsWith("https://")) continue
                if (!seenUrls.add(streamUrl)) continue
                val name = decodeHtmlEntities(o.optString("name", "")).replace(Regex("\\s+"), " ").trim()
                if (name.isEmpty() || isUnsafeContent(name)) continue
                val state = o.optString("state", "").trim()
                val country = o.optString("country", "").trim()
                val tags = o.optString("tags", "")
                    .split(",")
                    .map { it.trim() }
                    .filter { it.isNotBlank() && !isUnsafeContent(it) }
                    .take(2)
                    .joinToString(" · ")
                val bitrate = o.optInt("bitrate", 0)
                val freqMhz = parseFmFrequencyMhz(name)
                val freqLabel = if (freqMhz != null) String.format(Locale.US, "FM %.1f", freqMhz) else "网络 FM"
                val region = state.ifBlank { if (country.equals("Hong Kong", true)) "香港" else "国内" }
                val desc = buildList {
                    if (tags.isNotBlank()) add(tags)
                    if (bitrate > 0) add("${bitrate}kbps")
                    add("在线检索电台")
                }.joinToString(" · ")
                val uuid = o.optString("stationuuid", "").trim().ifBlank { "${name.hashCode()}_$i" }
                out.add(
                    FmStation(
                        id = "rb_$uuid",
                        name = name,
                        frequencyLabel = freqLabel,
                        frequencyMhz = freqMhz,
                        category = classifyOnlineFmCategory(name, tags, region),
                        region = region,
                        description = desc,
                        streamUrl = streamUrl,
                        logoUrl = o.optString("favicon", "").trim(),
                        isOnlineResult = true
                    )
                )
                if (out.size >= 16) break
            }
            if (out.size >= 16) break
        }
        out
    }

    fun loadCachedProvince(): String {
        return prefs.getString("detected_fm_province", "")?.trim().orEmpty()
    }

    fun saveCachedProvince(province: String) {
        val clean = normalizeProvinceName(province)
        if (clean.isNotEmpty() && !isUnsafeContent(clean)) {
            prefs.edit().putString("detected_fm_province", clean).apply()
        }
    }

    suspend fun detectCurrentProvince(): String? = withContext(Dispatchers.IO) {
        val ipApiProvince = runCatching {
            val raw = httpGetText(
                "http://ip-api.com/json/?lang=zh-CN&fields=status,country,regionName,city",
                timeoutMs = 4500,
                maxBytes = 64 * 1024
            ).trim()
            val obj = JSONObject(raw)
            if (obj.optString("status") == "success") {
                val region = obj.optString("regionName", "").ifBlank { obj.optString("city", "") }
                normalizeProvinceName(region)
            } else ""
        }.onFailure { err ->
            if (err is CancellationException) throw err
            TvDiagnostics.log("FM", "ip-api province lookup failed: ${err.message}")
        }.getOrDefault("")

        val detected = if (ipApiProvince.isNotBlank() && !isUnsafeContent(ipApiProvince)) {
            ipApiProvince
        } else {
            runCatching {
                val bytes = httpGetBytes(
                    "https://whois.pconline.com.cn/ipJson.jsp?json=true",
                    timeoutMs = 4500,
                    maxBytes = 64 * 1024
                )
                val raw = String(bytes, Charset.forName("GBK")).trim()
                val obj = JSONObject(raw)
                val region = obj.optString("pro", "").ifBlank { obj.optString("city", "") }
                normalizeProvinceName(region)
            }.onFailure { err ->
                if (err is CancellationException) throw err
                TvDiagnostics.log("FM", "pconline province lookup failed: ${err.message}")
            }.getOrDefault("")
        }

        if (detected.isNotBlank() && !isUnsafeContent(detected)) {
            saveCachedProvince(detected)
            detected
        } else {
            loadCachedProvince().ifBlank { null }
        }
    }

    private fun classifyOnlineFmCategory(name: String, tags: String, region: String): String {
        val combo = "$name $tags $region".lowercase(Locale.US)
        return when {
            combo.contains("中央") || combo.contains("cnr") || combo.contains("cri") -> "国家电台"
            combo.contains("粤") || combo.contains("香港") || combo.contains("广东") || combo.contains("珠江") -> "粤语港澳"
            combo.contains("交通") || combo.contains("traffic") -> "交通都市"
            combo.contains("故事") || combo.contains("文艺") || combo.contains("评书") || combo.contains("相声") -> "故事曲艺"
            combo.contains("怀旧") || combo.contains("经典") || combo.contains("oldies") || combo.contains("classic") -> "经典怀旧"
            combo.contains("新闻") || combo.contains("财经") || combo.contains("经济") || combo.contains("news") -> "新闻财经"
            else -> "音乐调频"
        }
    }

    // -------------------------------------------------------------------------
    // 4. China-Accelerated version.json Update Checker
    // -------------------------------------------------------------------------

    suspend fun checkForUpdate(): UpdateInfo = withContext(Dispatchers.IO) {
        val current = TvDiagnostics.APP_VERSION

        // 1. Try verified GitHub acceleration proxies first, falling back to direct GitHub origin last
        val manifestBase = "https://github.com/$GITHUB_REPO/releases/latest/download/version.json"
        val candidates = buildUpdateCandidateUrls(manifestBase)
        for (url in candidates) {
            val parsed = runCatching {
                val obj = JSONObject(httpGetText(url, timeoutMs = 5000))
                val latest = normalizeSemver(obj.optString("version", obj.optString("tag", "")))
                if (latest == "0.0.0" && obj.optString("version", "").isBlank()) return@runCatching null
                UpdateInfo(
                    currentVersion = current,
                    latestVersion = latest,
                    hasUpdate = compareSemver(latest, current) > 0,
                    releaseName = obj.optString("releaseName", "OpenTV v$latest"),
                    releaseNotes = obj.optString("releaseNotes", "OpenTV 新版本已发布。"),
                    downloadUrl = obj.optString("downloadUrl", "https://github.com/$GITHUB_REPO/releases/latest/download/OpenTV-release.apk"),
                    releaseUrl = obj.optString("releaseUrl", "https://github.com/$GITHUB_REPO/releases/tag/v$latest")
                )
            }.getOrNull()
            if (parsed != null) return@withContext parsed
        }

        // 2. Fallback to GitHub REST API latest release
        runCatching {
            val obj = JSONObject(
                httpGetText(
                    "https://api.github.com/repos/$GITHUB_REPO/releases/latest",
                    timeoutMs = 6000,
                    extraHeaders = mapOf("Accept" to "application/vnd.github+json")
                )
            )
            val latest = normalizeSemver(obj.optString("tag_name", current))
            val assets = obj.optJSONArray("assets")
            var apkUrl: String? = null
            if (assets != null) {
                for (i in 0 until assets.length()) {
                    val a = assets.optJSONObject(i) ?: continue
                    if (a.optString("name", "").endsWith(".apk", ignoreCase = true)) {
                        apkUrl = a.optString("browser_download_url", "").takeIf { it.isNotEmpty() }
                        break
                    }
                }
            }
            val htmlUrl = obj.optString("html_url", "https://github.com/$GITHUB_REPO/releases")
            UpdateInfo(
                currentVersion = current,
                latestVersion = latest,
                hasUpdate = compareSemver(latest, current) > 0,
                releaseName = obj.optString("name", "OpenTV v$latest"),
                releaseNotes = obj.optString("body", "OpenTV 新版本已发布。"),
                downloadUrl = apkUrl ?: htmlUrl,
                releaseUrl = htmlUrl
            )
        }.getOrElse {
            UpdateInfo(
                currentVersion = current,
                latestVersion = current,
                hasUpdate = false,
                releaseName = "OpenTV v$current",
                releaseNotes = "当前为最新本地版本。",
                downloadUrl = "https://github.com/$GITHUB_REPO/releases",
                releaseUrl = "https://github.com/$GITHUB_REPO/releases"
            )
        }
    }

    /**
     * Native in-app OTA APK downloader for Android TVs (no system browser needed):
     * - Automatically fails over across verified GitHub acceleration proxies, with direct GitHub origin last
     * - Streams to app cacheDir/updates/ with real-time progress callbacks
     * - Validates APK ZIP magic header (PK) and minimum size before returning
     */
    suspend fun downloadUpdateApk(
        downloadUrl: String,
        onProgress: (downloadedBytes: Long, totalBytes: Long) -> Unit
    ): File? = withContext(Dispatchers.IO) {
        val candidates = buildUpdateCandidateUrls(downloadUrl)

        val updatesDir = File(appContext.cacheDir, "updates").apply { mkdirs() }
        val partFile = File(updatesDir, "OpenTV-update.apk.part")
        val finalFile = File(updatesDir, "OpenTV-update.apk")

        for (candidate in candidates) {
            TvDiagnostics.log("OTA", "Downloading APK from $candidate")
            val ok = runCatching {
                if (partFile.exists()) partFile.delete()
                downloadBinaryWithRedirects(candidate, partFile, onProgress)
                verifyValidApk(partFile)
            }.getOrDefault(false)

            if (ok) {
                if (finalFile.exists()) finalFile.delete()
                if (partFile.renameTo(finalFile)) {
                    TvDiagnostics.log("OTA", "APK ready: ${finalFile.length()} bytes")
                    return@withContext finalFile
                }
            }
        }
        null
    }

    private fun downloadBinaryWithRedirects(
        urlStr: String,
        destFile: File,
        onProgress: (Long, Long) -> Unit
    ) {
        val client = OpenTvHttpClient.apiClient.newBuilder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(25, TimeUnit.SECONDS)
            .build()
        val req = Request.Builder().url(urlStr).get().build()
        client.newCall(req).execute().use { resp ->
            if (!resp.isSuccessful) throw IllegalStateException("HTTP ${resp.code}")
            val body = resp.body ?: throw IllegalStateException("Empty response body")
            val total = body.contentLength()
            body.byteStream().use { input ->
                FileOutputStream(destFile).use { output ->
                    val buf = ByteArray(16 * 1024)
                    var downloaded = 0L
                    var lastReportAt = 0L
                    while (true) {
                        val n = input.read(buf)
                        if (n <= 0) break
                        output.write(buf, 0, n)
                        downloaded += n
                        val now = System.currentTimeMillis()
                        if (now - lastReportAt >= 180L) {
                            lastReportAt = now
                            onProgress(downloaded, total)
                        }
                    }
                    output.flush()
                    onProgress(downloaded, if (total > 0L) total else downloaded)
                }
            }
        }
    }

    private fun verifyValidApk(file: File): Boolean {
        if (!file.exists() || file.length() < 500_000L) return false
        return runCatching {
            file.inputStream().use { s ->
                val b0 = s.read()
                val b1 = s.read()
                b0 == 0x50 && b1 == 0x4B
            }
        }.getOrDefault(false)
    }

    private fun normalizeSemver(raw: String): String {
        val m = Regex("""(\d+)\.(\d+)(?:\.(\d+))?""").find(raw) ?: return "0.0.0"
        return "${m.groupValues[1]}.${m.groupValues[2]}.${m.groupValues[3].ifEmpty { "0" }}"
    }

    private fun compareSemver(a: String, b: String): Int {
        val pa = normalizeSemver(a).split(".").map { it.toIntOrNull() ?: 0 }
        val pb = normalizeSemver(b).split(".").map { it.toIntOrNull() ?: 0 }
        for (i in 0..2) {
            if (pa[i] != pb[i]) return pa[i] - pb[i]
        }
        return 0
    }

    // -------------------------------------------------------------------------
    // Online Subtitle Search & Safe Binary Download (Xunlei Oracle Subtitle API)
    // -------------------------------------------------------------------------

    suspend fun searchSubtitles(keyword: String): List<SubtitleSearchItem> = withContext(Dispatchers.IO) {
        val clean = keyword.trim()
        if (clean.isEmpty() || isUnsafeContent(clean)) return@withContext emptyList()
        val encoded = URLEncoder.encode(clean, "UTF-8")
        val apiUrl = "https://api-shoulei-ssl.xunlei.com/oracle/subtitle?name=$encoded"
        val raw = runCatching {
            httpGetText(apiUrl, timeoutMs = 8000, maxBytes = 1024 * 1024)
        }.onFailure { err ->
            TvDiagnostics.log("SUB", "Subtitle search failed for '$clean': ${err.message}")
        }.getOrNull() ?: return@withContext emptyList()

        runCatching {
            val root = JSONObject(raw.trim())
            val data = root.optJSONArray("data") ?: return@runCatching emptyList()
            val supportedExts = setOf("srt", "ass", "ssa", "vtt", "zip")
            val seenUrls = HashSet<String>()
            val results = mutableListOf<SubtitleSearchItem>()
            for (i in 0 until data.length()) {
                val o = data.optJSONObject(i) ?: continue
                val url = o.optString("url", "").trim()
                if (!url.startsWith("http://") && !url.startsWith("https://")) continue
                if (!seenUrls.add(url)) continue
                val ext = o.optString("ext", "").trim().lowercase().ifEmpty {
                    url.substringAfterLast('.', "").substringBefore('?').lowercase()
                }
                if (ext.isNotEmpty() && ext !in supportedExts) continue
                val fileName = o.optString("name", "").trim()
                val simpleName = o.optString("simple_name", "").trim()
                val title = simpleName.ifBlank { fileName }.ifBlank { "在线字幕 #${i + 1}" }
                if (isUnsafeContent("$title $fileName")) continue
                val langArr = o.optJSONArray("languages")
                val langs = buildList {
                    if (langArr != null) {
                        for (j in 0 until langArr.length()) {
                            val l = langArr.optString(j, "").trim()
                            if (l.isNotEmpty()) add(l)
                        }
                    }
                }
                val langLabel = langs.joinToString("/").ifBlank { "中文字幕" }
                results.add(
                    SubtitleSearchItem(
                        id = o.optString("cid", "").ifBlank { "sub_${i}_${url.hashCode()}" },
                        title = title,
                        fileName = fileName.ifBlank { title },
                        url = url,
                        ext = ext.ifBlank { "srt" },
                        language = langLabel,
                        durationMs = o.optLong("duration", 0L).coerceAtLeast(0L),
                        score = o.optInt("score", 0)
                    )
                )
            }
            // Prioritize Chinese subtitles (简体/双语/中文) and SRT/VTT formats
            results.sortedWith(
                compareByDescending<SubtitleSearchItem> {
                    it.language.contains("简") || it.language.contains("中") || it.title.contains("简")
                }.thenByDescending {
                    it.ext == "srt" || it.ext == "vtt"
                }.thenByDescending { it.score }
            ).take(24)
        }.onFailure { err ->
            TvDiagnostics.log("SUB", "Subtitle parse failed: ${err.message}")
        }.getOrDefault(emptyList())
    }

    suspend fun downloadSubtitleBytes(urlStr: String): ByteArray? = withContext(Dispatchers.IO) {
        if (!urlStr.startsWith("http://") && !urlStr.startsWith("https://")) return@withContext null
        runCatching {
            httpGetBytes(urlStr, timeoutMs = 10_000, maxBytes = 4 * 1024 * 1024)
        }.onFailure { err ->
            TvDiagnostics.log("SUB", "Subtitle download failed: ${err.message}")
        }.getOrNull()
    }

    private fun isBlockedPrivateHost(host: String): Boolean {
        val addrs = runCatching { java.net.InetAddress.getAllByName(host) }.getOrNull() ?: return true
        if (addrs.isEmpty()) return true
        return addrs.any { addr ->
            val raw = addr.address
            val isIpv6Ula = raw.size == 16 && (raw[0].toInt() and 0xFE) == 0xFC
            val v4 = when {
                raw.size == 4 -> raw
                raw.size == 16 &&
                    (0..9).all { raw[it].toInt() == 0 } &&
                    (raw[10].toInt() and 0xFF) == 0xFF &&
                    (raw[11].toInt() and 0xFF) == 0xFF -> raw.copyOfRange(12, 16)
                else -> null
            }
            val isExtraPrivateV4 = if (v4 != null) {
                val b0 = v4[0].toInt() and 0xFF
                val b1 = v4[1].toInt() and 0xFF
                b0 == 0 ||
                    b0 == 10 ||
                    b0 == 127 ||
                    (b0 == 100 && b1 in 64..127) || // CGNAT 100.64.0.0/10
                    (b0 == 169 && b1 == 254) ||
                    (b0 == 172 && b1 in 16..31) ||
                    (b0 == 192 && b1 == 168) ||
                    (b0 == 198 && b1 in 18..19) // Benchmark 198.18.0.0/15
            } else false
            addr.isLoopbackAddress ||
                addr.isSiteLocalAddress ||
                addr.isLinkLocalAddress ||
                addr.isAnyLocalAddress ||
                addr.isMulticastAddress ||
                isIpv6Ula ||
                isExtraPrivateV4
        }
    }

    private fun httpGetBytes(
        urlStr: String,
        timeoutMs: Int = 8000,
        maxBytes: Int = 4 * 1024 * 1024
    ): ByteArray {
        val client = OpenTvHttpClient.apiClient.newBuilder()
            .connectTimeout(timeoutMs.toLong(), TimeUnit.MILLISECONDS)
            .readTimeout(timeoutMs.toLong(), TimeUnit.MILLISECONDS)
            .followRedirects(false)
            .followSslRedirects(false)
            .build()
        var current = urlStr
        for (hop in 0..4) {
            val parsed = URL(current)
            val proto = parsed.protocol.lowercase()
            if (proto != "http" && proto != "https") throw IllegalStateException("Unsupported scheme")
            val host = parsed.host
            if (host.isNullOrBlank() || isBlockedPrivateHost(host)) {
                throw IllegalStateException("Blocked host")
            }
            val req = Request.Builder().url(current).get().build()
            client.newCall(req).execute().use { resp ->
                if (resp.code in 300..399) {
                    val loc = resp.header("Location")
                    if (!loc.isNullOrBlank()) {
                        current = URL(parsed, loc).toString()
                        return@use
                    }
                }
                if (!resp.isSuccessful) throw IllegalStateException("HTTP ${resp.code}")
                val body = resp.body ?: throw IllegalStateException("Empty body")
                body.byteStream().use { stream ->
                    val out = ByteArrayOutputStream()
                    val buf = ByteArray(8192)
                    var total = 0
                    while (true) {
                        val n = stream.read(buf)
                        if (n <= 0) break
                        total += n
                        if (total > maxBytes) throw IllegalStateException("Subtitle payload exceeds maxBytes")
                        out.write(buf, 0, n)
                    }
                    return out.toByteArray()
                }
            }
        }
        throw IllegalStateException("Too many redirects")
    }

    // -------------------------------------------------------------------------
    // HTTP Helper
    // -------------------------------------------------------------------------

    private fun httpGetText(
        urlStr: String,
        timeoutMs: Int = 8000,
        maxBytes: Int = 2 * 1024 * 1024,
        extraHeaders: Map<String, String> = emptyMap(),
        connectTimeoutMs: Int = timeoutMs,
        maxRedirects: Int = 3
    ): String {
        val client = OpenTvHttpClient.apiClient.newBuilder()
            .connectTimeout(connectTimeoutMs.toLong(), TimeUnit.MILLISECONDS)
            .readTimeout(timeoutMs.toLong(), TimeUnit.MILLISECONDS)
            .followRedirects(maxRedirects > 0)
            .followSslRedirects(maxRedirects > 0)
            .build()
        val reqBuilder = Request.Builder().url(urlStr).get()
        extraHeaders.forEach { (k, v) -> reqBuilder.header(k, v) }
        client.newCall(reqBuilder.build()).execute().use { resp ->
            if (!resp.isSuccessful) throw IllegalStateException("HTTP ${resp.code}")
            val body = resp.body ?: return ""
            body.byteStream().use { stream ->
                val out = ByteArrayOutputStream()
                val buf = ByteArray(8192)
                var total = 0
                while (true) {
                    val n = stream.read(buf)
                    if (n <= 0) break
                    total += n
                    if (total > maxBytes) break
                    out.write(buf, 0, n)
                }
                return out.toString("UTF-8")
            }
        }
    }
}
