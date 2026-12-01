package com.opentv.app.data

import android.content.Context
import com.opentv.app.model.AppSettings
import com.opentv.app.model.AspectMode
import com.opentv.app.model.CloudSourceManifest
import com.opentv.app.model.FmStation
import com.opentv.app.model.LiveChannel
import com.opentv.app.model.LiveSource
import com.opentv.app.model.SubtitleSearchItem
import com.opentv.app.model.SubtitleStyleSettings
import com.opentv.app.model.UpdateInfo
import com.opentv.app.model.VodAggregatedGroup
import com.opentv.app.model.VodCategory
import com.opentv.app.model.VodEpisode
import com.opentv.app.model.VodItem
import com.opentv.app.model.VodPageResult
import com.opentv.app.model.VodSite
import com.opentv.app.model.VodWatchRecord
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.Locale
import java.util.zip.GZIPInputStream

/**
 * Pure Native OpenTV Data Repository:
 * - MyTVB-inspired Live TV source sync (integrates MyTVB tv2.json direct HLS + official channel logos
 *   alongside high-speed China IPv4/IPv6 M3U sources for reliable hardware playback)
 * - TVBox MacCMS v10 JSON VOD with category discovery & infinite-scroll pagination
 * - Popular Chinese FM Radio catalog (national, music, traffic, news, Cantonese, stories) & online CN/HK search
 * - China-accelerated version.json update check with GitHub Releases fallback
 * - SharedPreferences persistence for last watched live channel, FM favorites, sources & settings
 */
class OpenTvRepository(context: Context) {

    private val appContext = context.applicationContext
    private val prefs = appContext.getSharedPreferences("opentv_native_v3", Context.MODE_PRIVATE)

    companion object {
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
            // 国家电台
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

            // 音乐调频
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

            // 经典怀旧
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

            // 交通都市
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

            // 新闻财经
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

            // 粤语港澳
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

            // 故事曲艺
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

        fun filterFmStations(
            stations: List<FmStation>,
            category: String,
            query: String,
            favoriteIds: Set<String>
        ): List<FmStation> {
            val cleanQ = query.trim().lowercase(Locale.US)
            return stations.filter { st ->
                val catOk = when (category) {
                    "全部", "" -> true
                    "收藏" -> st.id in favoriteIds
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

        private const val GITHUB_REPO = "haocaobaogu/OpenTV"
        private const val CLOUD_MANIFEST_URL =
            "https://raw.githubusercontent.com/$GITHUB_REPO/main/sources/manifest.json"
        private const val NIUBIHU_TVBOX_URL =
            "https://raw.githubusercontent.com/niubihu1/tvbox/main/1.json"
        private const val MYTVB_TV2_URL =
            "https://raw.githubusercontent.com/qianxuntudou-ops/MyTVB/main/app/src/main/assets/tv-web/js/cctv/tv2.json"
        private const val MYTVB_LOGO_BASE =
            "https://fastly.jsdelivr.net/gh/qianxuntudou-ops/MyTVB@main/logos/"

        // MyTVB-inspired curated channel grouping order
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

        // Strict content safety filter: excludes adult/NSFW/18+ and politically sensitive channels/VOD items
        // Kept 100% identical with scripts/maintain-sources.mjs (verified by scripts/verify-safety-rules.mjs)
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

        val BUILTIN_LIVE_SOURCES = listOf(
            LiveSource(
                id = "vbskycn-ipv4",
                name = "vbskycn 直播源 (IPv4)",
                url = "https://raw.githubusercontent.com/vbskycn/iptv/master/tv/iptv4.m3u",
                description = "来自 github.com/vbskycn/iptv 的高可用 IPv4 直连源，涵盖央视、卫视、电影、地方与纪录频道，自带台标"
            ),
            LiveSource(
                id = "mytvb-official",
                name = "MyTVB 官方直连源 (tv2.json)",
                url = MYTVB_TV2_URL,
                description = "同步 MyTVB 纯直连高清流与官方台标（已自动过滤网页链接）"
            )
        )

        // Verified MacCMS v10 JSON (type=1) VOD sites strictly from https://github.com/niubihu1/tvbox/main/1.json
        val BUILTIN_VOD_SITES = listOf(
            VodSite("niubihu-www-hongniuzy2-com", "红牛资源", "https://www.hongniuzy2.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-bfzyapi-com", "暴风资源", "https://bfzyapi.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-subocaiji-com", "速博资源", "https://subocaiji.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-xiguazy-tv", "西瓜资源", "https://xiguazy.tv/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-api-wujinapi-com", "无尽资源", "https://api.wujinapi.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-www-mdzyapi-com", "魔都资源", "https://www.mdzyapi.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-cdn-dzzyapi-com", "大众影视", "https://cdn.dzzyapi.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-ikunzyapi-com", "ikun资源", "https://ikunzyapi.com/api.php/provide/vod/from/ikm3u8/at/json/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-cj-lziapi-com", "量子资源", "https://cj.lziapi.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-cj-ffzyapi-com", "非凡资源", "http://cj.ffzyapi.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-api-maoyanapi-top", "猫眼资源", "https://api.maoyanapi.top/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-subocj-com", "速播资源", "https://subocj.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-360zy-com", "360zy", "https://360zy.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-cj-rycjapi-com", "如意资源", "https://cj.rycjapi.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-api-ukuapi-com", "影视 尤酷", "https://api.ukuapi.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-api-1080zyku-com", "优质资源", "https://api.1080zyku.com/inc/api_mac10.php", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-api-apibdzy-com", "百度资源", "https://api.apibdzy.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-jinyingzy-com", "金鹰资源", "http://jinyingzy.com/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-api-xinlangapi-com", "新浪资源", "https://api.xinlangapi.com/xinlangapi.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-taopianapi-com", "淘片资源", "https://taopianapi.com/cjapi/mc/vod/json.html", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
            VodSite("niubihu-api-zuidapi-com", "最大资源", "https://api.zuidapi.com/api.php/provide/vod/", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8")
        )

        private val FEATURED_ENTRIES = listOf(
            Triple("CGTN 国际频道", "https://english-livebkali.cgtn.com/live/encgtn.m3u8", "精选直播"),
            Triple("CGTN 纪录频道", "https://news.cgtn.com/resource/live/document/cgtn-doc.m3u8", "精选直播"),
            Triple("Red Bull TV 极限体育", "https://rbmn-live.akamaized.net/hls/live/590964/BoRB-AT/master.m3u8", "体育竞技")
        )
    }

    // -------------------------------------------------------------------------
    // Local Persistence
    // -------------------------------------------------------------------------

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
        return AppSettings(
            highestQuality = prefs.getBoolean("highest_quality", true),
            aspectMode = aspect,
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

    fun loadLiveSources(): List<LiveSource> {
        val raw = prefs.getString("live_sources_json", null) ?: return BUILTIN_LIVE_SOURCES
        return runCatching {
            val arr = JSONArray(raw)
            val list = mutableListOf<LiveSource>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                list.add(
                    LiveSource(
                        id = o.optString("id"),
                        name = o.optString("name"),
                        url = o.optString("url"),
                        description = o.optString("description"),
                        enabled = o.optBoolean("enabled", true),
                        builtin = o.optBoolean("builtin", false)
                    )
                )
            }
            if (list.isEmpty()) BUILTIN_LIVE_SOURCES else {
                val allowedBuiltinIds = BUILTIN_LIVE_SOURCES.map { it.id }.toSet()
                val savedById = list
                    .filterNot { isUnsafeContent("${it.id} ${it.name} ${it.url}") }
                    .associateBy { it.id }
                val activeBuiltins = BUILTIN_LIVE_SOURCES.map { b ->
                    val prev = savedById[b.id]
                    if (prev != null) b.copy(enabled = prev.enabled) else b
                }
                val customSources = list.filter { src ->
                    !src.builtin &&
                        src.id !in allowedBuiltinIds &&
                        !isUnsafeContent("${src.id} ${src.name} ${src.url}")
                }
                activeBuiltins + customSources
            }
        }.getOrDefault(BUILTIN_LIVE_SOURCES)
    }

    fun saveLiveSources(sources: List<LiveSource>) {
        val arr = JSONArray()
        sources.forEach { s ->
            arr.put(JSONObject().apply {
                put("id", s.id)
                put("name", s.name)
                put("url", s.url)
                put("description", s.description)
                put("enabled", s.enabled)
                put("builtin", s.builtin)
            })
        }
        prefs.edit().putString("live_sources_json", arr.toString()).apply()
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
            list.sortedByDescending { it.updatedAt }.take(20)
        }.getOrDefault(emptyList())
    }

    fun saveVodHistory(records: List<VodWatchRecord>) {
        val arr = JSONArray()
        records.take(20).forEach { r ->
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

    fun loadFmFavorites(): Set<String> =
        prefs.getStringSet("fm_favorites_v1", emptySet())?.toSet() ?: emptySet()

    fun saveFmFavorites(ids: Set<String>) {
        prefs.edit().putStringSet("fm_favorites_v1", ids).apply()
    }

    fun loadLastFmStationId(): String? = prefs.getString("last_fm_station_id", null)

    fun saveLastFmStationId(id: String) {
        prefs.edit().putString("last_fm_station_id", id).apply()
    }

    // -------------------------------------------------------------------------
    // 0. GitHub Automated Cloud Source Manifest (Daily GitHub Actions Curator)
    // -------------------------------------------------------------------------

    fun loadCachedCloudManifest(): CloudSourceManifest? {
        val raw = prefs.getString("cloud_manifest_json", null) ?: return null
        return parseCloudSourceManifest(raw)
    }

    suspend fun fetchCloudSourceManifest(): CloudSourceManifest? = withContext(Dispatchers.IO) {
        // Directly sync standard MacCMS v10 (type=1) VOD sites from https://github.com/niubihu1/tvbox/main/1.json
        val niubihuSites = fetchNiubihuVodSites()
        if (niubihuSites.isNotEmpty()) {
            val nowLabel = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(java.util.Date())
            val manifest = CloudSourceManifest(
                updatedAt = "niubihu1/tvbox · $nowLabel",
                vodSites = niubihuSites,
                liveSources = BUILTIN_LIVE_SOURCES
            )
            saveCachedCloudManifest(manifest)
            TvDiagnostics.log(
                "CLOUD",
                "Synced niubihu1/tvbox (1.json): ${niubihuSites.size} MacCMS v10 VOD sites"
            )
            return@withContext manifest
        }

        val candidates = buildGithubMirrors(CLOUD_MANIFEST_URL)
        for (url in candidates) {
            val raw = runCatching {
                httpGetText(url, timeoutMs = 7000, maxBytes = 1024 * 1024)
            }.getOrNull()
            if (!raw.isNullOrBlank()) {
                val parsed = parseCloudSourceManifest(raw)
                if (parsed != null && (parsed.vodSites.isNotEmpty() || parsed.liveSources.isNotEmpty())) {
                    prefs.edit().putString("cloud_manifest_json", raw).apply()
                    TvDiagnostics.log(
                        "CLOUD",
                        "Synced cloud manifest (${parsed.updatedAt}): ${parsed.vodSites.size} VOD, ${parsed.liveSources.size} Live"
                    )
                    return@withContext parsed
                }
            }
        }
        null
    }

    private fun fetchNiubihuVodSites(): List<VodSite> {
        val candidates = buildGithubMirrors(NIUBIHU_TVBOX_URL)
        for (url in candidates) {
            val raw = runCatching {
                httpGetText(url, timeoutMs = 8000, maxBytes = 2 * 1024 * 1024)
            }.getOrNull()
            if (!raw.isNullOrBlank()) {
                val parsed = parseNiubihuTvboxJson(raw)
                if (parsed.isNotEmpty()) return parsed
            }
        }
        return emptyList()
    }

    private fun parseNiubihuTvboxJson(raw: String): List<VodSite> {
        return runCatching {
            val cleaned = raw.replace(Regex("(?m)^\\s*//.*$"), "").trim()
            val root = JSONObject(cleaned)
            val sitesArr = root.optJSONArray("sites") ?: return@runCatching emptyList()
            val seenHosts = HashSet<String>()
            val out = mutableListOf<VodSite>()
            for (i in 0 until sitesArr.length()) {
                val s = sitesArr.optJSONObject(i) ?: continue
                if (s.optInt("type", -1) != 1) continue
                val rawApi = s.optString("api", "").trim()
                val api = normalizeVodApiUrl(rawApi) ?: continue
                val rawName = s.optString("name", "").trim()
                val rawKey = s.optString("key", "").trim()
                if (isUnsafeContent("$rawName $rawKey $api")) continue
                val host = runCatching { URL(api).host.lowercase(Locale.US) }.getOrNull().orEmpty()
                if (host.isEmpty() || !seenHosts.add(host)) continue
                // Skip IP-only non-m3u8 aggregator endpoints
                if (Regex("^\\d+\\.\\d+\\.\\d+\\.\\d+$").matches(host)) continue
                val displayName = cleanNiubihuSiteName(rawName.ifBlank { rawKey }, host)
                if (isUnsafeContent(displayName)) continue
                val id = "niubihu-${host.replace(Regex("[^a-z0-9]"), "-").take(28)}"
                out.add(
                    VodSite(
                        id = id,
                        name = displayName,
                        api = api,
                        description = "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8",
                        enabled = true,
                        builtin = true
                    )
                )
            }
            out
        }.getOrDefault(emptyList())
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

    private fun saveCachedCloudManifest(manifest: CloudSourceManifest) {
        runCatching {
            val root = JSONObject().apply {
                put("updatedAtBeijing", manifest.updatedAt)
                put("vodSites", JSONArray().apply {
                    manifest.vodSites.forEach { s ->
                        put(JSONObject().apply {
                            put("id", s.id)
                            put("name", s.name)
                            put("api", s.api)
                            put("description", s.description)
                            put("enabled", s.enabled)
                            put("latencyMs", s.latencyMs)
                            put("sampleCount", s.sampleCount)
                        })
                    }
                })
                put("liveSources", JSONArray().apply {
                    manifest.liveSources.forEach { l ->
                        put(JSONObject().apply {
                            put("id", l.id)
                            put("name", l.name)
                            put("url", l.url)
                            put("description", l.description)
                            put("enabled", l.enabled)
                            put("channelCount", l.lastCount)
                            put("latencyMs", l.latencyMs)
                        })
                    }
                })
            }
            prefs.edit().putString("cloud_manifest_json", root.toString()).apply()
        }
    }

    private fun parseCloudSourceManifest(raw: String): CloudSourceManifest? {
        return runCatching {
            val root = JSONObject(raw.trim())
            val updatedAt = root.optString("updatedAtBeijing", "").ifBlank {
                root.optString("updatedAt", "")
            }
            val vodArr = root.optJSONArray("vodSites")
            val vodList = mutableListOf<VodSite>()
            if (vodArr != null) {
                for (i in 0 until vodArr.length()) {
                    val o = vodArr.optJSONObject(i) ?: continue
                    val id = o.optString("id", "").trim()
                    val name = o.optString("name", "").trim()
                    val api = o.optString("api", "").trim()
                    if (id.isEmpty() || !id.startsWith("niubihu-") || name.isEmpty() || !api.startsWith("http")) continue
                    if (isUnsafeContent("$id $name $api")) continue
                    vodList.add(
                        VodSite(
                            id = id,
                            name = name,
                            api = api,
                            description = o.optString("description", "来自 niubihu1/tvbox (1.json) · MacCMS v10 直连 m3u8"),
                            enabled = o.optBoolean("enabled", true),
                            builtin = true,
                            latencyMs = o.optInt("latencyMs", 0),
                            sampleCount = o.optInt("sampleCount", 0)
                        )
                    )
                }
            }

            val liveArr = root.optJSONArray("liveSources")
            val liveList = mutableListOf<LiveSource>()
            if (liveArr != null) {
                for (i in 0 until liveArr.length()) {
                    val o = liveArr.optJSONObject(i) ?: continue
                    val id = o.optString("id", "").trim()
                    val name = o.optString("name", "").trim()
                    val url = o.optString("url", "").trim()
                    if (id.isEmpty() || name.isEmpty() || url.isEmpty()) continue
                    if (isUnsafeContent("$id $name $url")) continue
                    liveList.add(
                        LiveSource(
                            id = id,
                            name = name,
                            url = url,
                            description = o.optString("description", "GitHub 云端每日测速高清直播源"),
                            enabled = o.optBoolean("enabled", true),
                            builtin = true,
                            lastCount = o.optInt("channelCount", 0),
                            latencyMs = o.optInt("latencyMs", 0)
                        )
                    )
                }
            }

            if (vodList.isEmpty() && liveList.isEmpty()) null
            else CloudSourceManifest(
                updatedAt = updatedAt,
                vodSites = vodList,
                liveSources = liveList
            )
        }.getOrNull()
    }

    // -------------------------------------------------------------------------
    // 1. Live TV Source Sync (MyTVB tv2.json + Official Logos + High-Speed M3U)
    // -------------------------------------------------------------------------

    private data class ParsedLiveEntry(
        val name: String,
        val url: String,
        val category: String,
        val logoUrl: String = ""
    )

    suspend fun syncLiveSources(sources: List<LiveSource>): Pair<List<LiveChannel>, List<LiveSource>> =
        withContext(Dispatchers.IO) {
            val activeSources = sources.filter { it.enabled }
            val results = coroutineScope {
                activeSources.map { src ->
                    async {
                        if (src.url == "builtin://featured") {
                            src to FEATURED_ENTRIES.map { ParsedLiveEntry(it.first, it.second, it.third) }
                        } else {
                            val entries = fetchAndParseLiveSource(src.url)
                            TvDiagnostics.log("SYNC", "${src.name}: ${entries.size} streams")
                            src to entries
                        }
                    }
                }.awaitAll()
            }

            val updatedSources = sources.map { src ->
                val matched = results.find { it.first.id == src.id }
                if (matched != null) {
                    src.copy(lastCount = matched.second.size, lastOk = matched.second.isNotEmpty())
                } else src
            }

            val merged = LinkedHashMap<String, Pair<String, LinkedHashSet<String>>>()
            val displayNames = LinkedHashMap<String, String>()
            val parsedLogos = LinkedHashMap<String, String>()

            for ((_, entries) in results) {
                for (entry in entries) {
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
                    if (entry.logoUrl.isNotBlank() && parsedLogos[key].isNullOrBlank()) {
                        parsedLogos[key] = entry.logoUrl
                    }
                }
            }

            if (merged.isEmpty()) {
                for ((name, url, cat) in FEATURED_ENTRIES) {
                    val key = normalizeChannelKey(name)
                    displayNames.putIfAbsent(key, name)
                    merged.getOrPut(key) { cat to linkedSetOf() }.second.add(url)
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
                LiveChannel(
                    id = key,
                    name = display,
                    category = cat,
                    routes = urls.toList(),
                    number = idx + 1,
                    logoUrl = resolveMyTvbLogo(display).ifBlank { parsedLogos[key].orEmpty() }
                )
            }
            TvDiagnostics.log("SYNC", "Merged ${channels.size} unique live channels (vbskycn + MyTVB)")
            channels to updatedSources
        }

    private fun fetchAndParseLiveSource(url: String): List<ParsedLiveEntry> {
        val candidates = buildGithubMirrors(url)
        for (candidate in candidates) {
            val text = runCatching { httpGetText(candidate, timeoutMs = 8000, maxBytes = 4 * 1024 * 1024) }.getOrNull()
            if (!text.isNullOrBlank()) {
                val trimmed = text.trimStart()
                val parsed = if (trimmed.startsWith("{") && trimmed.contains("\"vods\"")) {
                    parseMyTvbTv2Json(trimmed)
                } else {
                    parsePlaylist(text)
                }
                if (parsed.isNotEmpty()) return parsed
            }
        }
        return emptyList()
    }

    /**
     * Parses qianxuntudou-ops/MyTVB tv2.json and extracts all direct native-playable HLS/stream URLs
     * (including `live.html?url=https://...m3u8` and direct `.m3u8`/`.flv` streams).
     */
    private fun parseMyTvbTv2Json(raw: String): List<ParsedLiveEntry> {
        val result = ArrayList<ParsedLiveEntry>(128)
        runCatching {
            val root = JSONObject(raw)
            val groups = root.optJSONArray("data") ?: return@runCatching
            for (g in 0 until groups.length()) {
                val grp = groups.optJSONObject(g) ?: continue
                val grpName = grp.optString("name", "").trim()
                if (isUnsafeContent(grpName)) continue
                val vods = grp.optJSONArray("vods") ?: continue
                for (i in 0 until vods.length()) {
                    val v = vods.optJSONObject(i) ?: continue
                    val name = v.optString("name", "").trim()
                    if (isUnsafeContent(name)) continue
                    val rawUrl = v.optString("url", "").trim()
                    val directUrl = extractDirectStreamFromMyTvb(rawUrl) ?: continue
                    val mappedGroup = when {
                        grpName.contains("央视") -> grpName
                        grpName == "卫视" || name.contains("卫视") -> "卫视"
                        grpName == "少儿" -> "少儿"
                        grpName == "教育" -> "教育"
                        else -> "地方台"
                    }
                    result.add(ParsedLiveEntry(name, directUrl, mappedGroup))
                }
            }
        }
        return result
    }

    private fun extractDirectStreamFromMyTvb(rawUrl: String): String? {
        if (rawUrl.isBlank()) return null
        val extracted = when {
            rawUrl.contains("live.html?url=", ignoreCase = true) ->
                rawUrl.substringAfter("url=").substringBefore("&").trim()
            else -> rawUrl
        }
        return if (isPlayableDirectStreamUrl(extracted)) extracted else null
    }

    private fun isPlayableDirectStreamUrl(url: String): Boolean {
        val lower = url.trim().lowercase(Locale.US)
        if (!(lower.startsWith("http://") || lower.startsWith("https://") ||
                lower.startsWith("rtmp://") || lower.startsWith("rtsp://"))
        ) {
            return false
        }
        val pathOnly = lower.substringBefore("?").substringBefore("#")
        // Reject HTML/webpage wrappers (e.g. https://tv.cctv.com/live/cctv1/) that cannot be decoded by ExoPlayer
        if (pathOnly.endsWith(".html") || pathOnly.endsWith(".shtml") || pathOnly.endsWith(".htm") ||
            pathOnly.endsWith("/") || lower.contains("tv.cctv.com/live/")
        ) {
            return false
        }
        return pathOnly.endsWith(".m3u8") ||
            pathOnly.endsWith(".m3u") ||
            pathOnly.endsWith(".flv") ||
            pathOnly.endsWith(".ts") ||
            pathOnly.endsWith(".mp4") ||
            pathOnly.endsWith(".mpd") ||
            lower.contains(".m3u8?") ||
            lower.contains(".flv?") ||
            lower.contains(".ts?") ||
            lower.contains("/hls/") ||
            lower.contains("type=m3u8") ||
            lower.contains("format=hls") ||
            lower.startsWith("rtmp://") ||
            lower.startsWith("rtsp://")
    }

    /**
     * Maps normalized channel names to MyTVB official high-res channel logo PNG files.
     */
    private fun resolveMyTvbLogo(name: String): String {
        val upper = name.uppercase(Locale.US).replace(" ", "").replace("-", "")
        val file = when {
            upper.startsWith("CCTV8K") -> "CCTV8K.png"
            upper.startsWith("CCTV4K") -> "CCTV4K.png"
            upper.startsWith("CCTV5+") -> "CCTV5+.png"
            else -> {
                val m = Regex("""^CCTV(\d{1,2})""").find(upper)
                val num = m?.groupValues?.getOrNull(1)?.toIntOrNull()
                if (num != null && num in 1..17) "CCTV$num.png" else null
            }
        }
        return if (file != null) "$MYTVB_LOGO_BASE$file" else ""
    }

    private fun parsePlaylist(raw: String): List<ParsedLiveEntry> {
        val result = ArrayList<ParsedLiveEntry>(256)
        val lines = raw.replace("\r", "").split("\n")
        if (raw.contains("#EXTINF", ignoreCase = true)) {
            var pendingName = ""
            var pendingGroup = ""
            var pendingLogo = ""
            val groupRegex = Regex("""group-title="([^"]*)"""", RegexOption.IGNORE_CASE)
            val logoRegex = Regex("""tvg-logo="([^"]*)"""", RegexOption.IGNORE_CASE)
            for (line in lines) {
                val trimmed = line.trim()
                if (trimmed.isEmpty()) continue
                if (trimmed.startsWith("#EXTINF", ignoreCase = true)) {
                    pendingGroup = groupRegex.find(trimmed)?.groupValues?.getOrNull(1)?.trim() ?: ""
                    pendingLogo = logoRegex.find(trimmed)?.groupValues?.getOrNull(1)?.trim() ?: ""
                    pendingName = trimmed.substringAfterLast(",", "").trim()
                } else if (!trimmed.startsWith("#") && (trimmed.startsWith("http://") || trimmed.startsWith("https://"))) {
                    val streamUrl = trimmed.substringBefore("$").trim()
                    if (pendingName.isNotEmpty() && streamUrl.isNotEmpty() &&
                        !pendingGroup.contains("更新时间") &&
                        !pendingName.contains("更新时间") &&
                        !isUnsafeContent(pendingName) && !isUnsafeContent(pendingGroup) &&
                        !streamUrl.lowercase(Locale.US).endsWith(".html") &&
                        !streamUrl.lowercase(Locale.US).endsWith(".htm")
                    ) {
                        result.add(ParsedLiveEntry(pendingName, streamUrl, pendingGroup, pendingLogo))
                    }
                    pendingName = ""
                    pendingLogo = ""
                }
            }
        } else {
            var currentGroup = ""
            for (line in lines) {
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
                        val u = single.substringBefore("$").trim()
                        if ((u.startsWith("http://") || u.startsWith("https://")) &&
                            !u.lowercase(Locale.US).endsWith(".html") &&
                            !u.lowercase(Locale.US).endsWith(".htm")
                        ) {
                            result.add(ParsedLiveEntry(name, u, currentGroup))
                        }
                    }
                }
            }
        }
        return result
    }

    private fun buildGithubMirrors(url: String): List<String> {
        if (!url.startsWith("https://raw.githubusercontent.com/")) return listOf(url)
        val rest = url.removePrefix("https://raw.githubusercontent.com/")
        val parts = rest.split("/", limit = 4)
        val jsd = if (parts.size == 4) {
            "https://fastly.jsdelivr.net/gh/${parts[0]}/${parts[1]}@${parts[2]}/${parts[3]}"
        } else null
        return listOfNotNull(
            "https://ghfast.top/$url",
            "https://gh-proxy.com/$url",
            jsd,
            url
        )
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
        val sep = if (site.api.contains("?")) "&" else "?"
        val typeParam = if (typeId.isNotBlank()) "&t=${URLEncoder.encode(typeId, "UTF-8")}" else ""
        val detailUrl = "${site.api}${sep}ac=detail&pg=$page$typeParam"
        val categories = if (page == 1 && typeId.isBlank()) {
            fetchVodCategories(site)
        } else emptyList()
        val res = parseVodPageResponse(site, detailUrl, page)
        res.copy(categories = categories)
    }

    private fun fetchVodCategories(site: VodSite): List<VodCategory> {
        return runCatching {
            val sep = if (site.api.contains("?")) "&" else "?"
            val text = httpGetText("${site.api}${sep}ac=list&pg=1", timeoutMs = 5500, maxBytes = 512 * 1024)
            val root = JSONObject(text)
            val arr = root.optJSONArray("class") ?: return@runCatching emptyList()
            val out = mutableListOf<VodCategory>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val id = o.optString("type_id", "").trim()
                val name = o.optString("type_name", "").trim()
                if (id.isNotEmpty() && name.isNotEmpty() && !isUnsafeContent(name)) {
                    out.add(VodCategory(id = id, name = name))
                }
            }
            out.take(14)
        }.getOrDefault(emptyList())
    }

    suspend fun searchVod(sites: List<VodSite>, keyword: String, page: Int = 1): VodPageResult =
        withContext(Dispatchers.IO) {
            val q = URLEncoder.encode(keyword.trim(), "UTF-8")
            val enabled = sites.filter { it.enabled }.take(6)
            val pages = coroutineScope {
                enabled.map { site ->
                    async {
                        val sep = if (site.api.contains("?")) "&" else "?"
                        parseVodPageResponse(site, "${site.api}${sep}ac=detail&wd=$q&pg=$page", page)
                    }
                }.awaitAll()
            }
            val merged = pages.flatMap { it.items }
            val maxPageCount = pages.maxOfOrNull { it.pageCount } ?: page
            VodPageResult(items = merged, page = page, pageCount = maxPageCount)
        }

    private fun parseVodPageResponse(site: VodSite, url: String, requestedPage: Int): VodPageResult {
        return runCatching {
            val text = httpGetText(url, timeoutMs = 8000, maxBytes = 2 * 1024 * 1024)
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
        val manifestBase = "https://github.com/$GITHUB_REPO/releases/latest/download/version.json"
        val candidates = listOf(
            "https://ghfast.top/$manifestBase",
            "https://gh-proxy.com/$manifestBase",
            manifestBase
        )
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
     * - Automatically fails over across China GitHub acceleration mirrors
     * - Streams to app cacheDir/updates/ with real-time progress callbacks
     * - Validates APK ZIP magic header (PK) and minimum size before returning
     */
    suspend fun downloadUpdateApk(
        downloadUrl: String,
        onProgress: (downloadedBytes: Long, totalBytes: Long) -> Unit
    ): File? = withContext(Dispatchers.IO) {
        val candidates = if (downloadUrl.startsWith("https://github.com/")) {
            listOf(
                "https://ghfast.top/$downloadUrl",
                "https://gh-proxy.com/$downloadUrl",
                downloadUrl
            )
        } else {
            listOf(downloadUrl)
        }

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
        var current = urlStr
        for (hop in 0..5) {
            val conn = (URL(current).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 10_000
                readTimeout = 25_000
                instanceFollowRedirects = false
                setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36 Chrome/126.0.0.0 Safari/537.36")
            }
            try {
                val code = conn.responseCode
                if (code in 300..399) {
                    val loc = conn.getHeaderField("Location")
                    if (!loc.isNullOrBlank()) {
                        current = URL(URL(current), loc).toString()
                        continue
                    }
                }
                if (code !in 200..299) throw IllegalStateException("HTTP $code")
                val total = conn.contentLengthLong
                conn.inputStream.use { input ->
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
                return
            } finally {
                conn.disconnect()
            }
        }
        throw IllegalStateException("Too many redirects while downloading APK")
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
        var current = urlStr
        for (hop in 0..4) {
            val parsed = URL(current)
            val proto = parsed.protocol.lowercase()
            if (proto != "http" && proto != "https") throw IllegalStateException("Unsupported scheme")
            val host = parsed.host
            if (host.isNullOrBlank() || isBlockedPrivateHost(host)) {
                throw IllegalStateException("Blocked host")
            }
            val conn = (parsed.openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = timeoutMs
                readTimeout = timeoutMs
                instanceFollowRedirects = false
                setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36 Chrome/126.0.0.0 Safari/537.36")
                setRequestProperty("Accept-Encoding", "gzip")
            }
            try {
                val code = conn.responseCode
                if (code in 300..399) {
                    val loc = conn.getHeaderField("Location")
                    if (!loc.isNullOrBlank()) {
                        current = URL(parsed, loc).toString()
                        continue
                    }
                }
                if (code !in 200..299) throw IllegalStateException("HTTP $code")
                val rawStream = if ("gzip".equals(conn.contentEncoding, ignoreCase = true)) {
                    GZIPInputStream(conn.inputStream)
                } else {
                    conn.inputStream
                }
                rawStream.use { stream ->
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
            } finally {
                conn.disconnect()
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
        extraHeaders: Map<String, String> = emptyMap()
    ): String {
        var current = urlStr
        for (hop in 0..3) {
            val conn = (URL(current).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = timeoutMs
                readTimeout = timeoutMs
                instanceFollowRedirects = false
                setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android TV) AppleWebKit/537.36 Chrome/126.0.0.0 Safari/537.36")
                setRequestProperty("Accept-Encoding", "gzip")
                extraHeaders.forEach { (k, v) -> setRequestProperty(k, v) }
            }
            try {
                val code = conn.responseCode
                if (code in 300..399) {
                    val loc = conn.getHeaderField("Location")
                    if (!loc.isNullOrBlank()) {
                        current = URL(URL(current), loc).toString()
                        continue
                    }
                }
                if (code !in 200..299) throw IllegalStateException("HTTP $code")
                val rawStream = if ("gzip".equals(conn.contentEncoding, ignoreCase = true)) {
                    GZIPInputStream(conn.inputStream)
                } else {
                    conn.inputStream
                }
                rawStream.use { stream ->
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
            } finally {
                conn.disconnect()
            }
        }
        throw IllegalStateException("Too many redirects")
    }
}
