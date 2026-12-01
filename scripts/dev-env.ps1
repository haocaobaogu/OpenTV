# OpenTV local Android debugging environment (this workstation only)
# Dot-source: . .\scripts\dev-env.ps1

$env:JAVA_HOME      = "D:\dev\openjdk17"
$env:ANDROID_HOME   = "D:\dev\android-sdk"
$env:ANDROID_SDK_ROOT = $env:ANDROID_HOME
$env:GRADLE_HOME    = "D:\dev\gradle-8.10.2"

$env:PATH = @(
    "$env:JAVA_HOME\bin",
    "$env:ANDROID_HOME\platform-tools",
    "$env:ANDROID_HOME\build-tools\35.0.0",
    "$env:ANDROID_HOME\cmdline-tools\latest\bin",
    "$env:GRADLE_HOME\bin",
    $env:PATH
) -join ";"

# MuMu 15 exposes adb over TCP on 127.0.0.1:7555
$env:MUMU_ADB_SERIAL = "127.0.0.1:7555"
$env:OPEN_TV_APP_ID  = "com.opentv.app"
$env:OPEN_TV_ACTIVITY = "com.opentv.app/.MainActivity"

# Release signing. Both debug and release builds use the release keystore when it is present, so a
# locally built APK always shares the certificate of an installed build (no signature mismatch when
# installing over an existing one).
#
# The credentials deliberately live OUTSIDE the repo: this repository is public, and a tracked
# keystore password would let anyone sign an APK that silently updates over a real install. Point
# OPTV_SIGNING_ENV at your own file, or create the default one with these variables:
#   $env:KEYSTORE_PATH / $env:KEYSTORE_PASSWORD / $env:KEY_ALIAS / $env:KEY_PASSWORD
$__signingEnv = if ($env:OPTV_SIGNING_ENV) {
    $env:OPTV_SIGNING_ENV
} else {
    "E:\project\opentv-jks\signing.env.ps1"
}
if (Test-Path $__signingEnv) {
    . $__signingEnv
} elseif (Test-Path "E:\project\opentv-jks\opentv.jks") {
    Write-Warning "找到签名密钥库但缺少凭据文件 $__signingEnv；将回退到 debug.keystore 签名。"
}
Remove-Variable __signingEnv -ErrorAction SilentlyContinue

$global:ApkDebug = "E:\project\OpenTV\app\build\outputs\apk\debug\app-debug.apk"
$global:RepoRoot = "E:\project\OpenTV"

function Connect-Mumu {
    param([string]$Serial = $env:MUMU_ADB_SERIAL)
    adb start-server | Out-Null
    adb connect $Serial | Out-Null
    $state = (adb devices | Select-String ([regex]::Escape($Serial)))
    if (-not $state) { throw "MuMu 未连接: $Serial" }
    if ($state -notmatch '\bdevice\b') { throw "MuMu 状态异常: $state" }
    adb -s $Serial shell "getprop ro.product.model"
}

function Build-Debug {
    param([switch]$Install)
    Push-Location $global:RepoRoot
    try {
        gradle :app:assembleDebug --no-daemon --console=plain
        if ($LASTEXITCODE -ne 0) { throw "构建失败, exit=$LASTEXITCODE" }
    } finally { Pop-Location }
    if ($Install) { Install-Debug }
}

function Install-Debug {
    if (-not (Test-Path $global:ApkDebug)) { throw "APK 不存在，请先构建: $global:ApkDebug" }
    adb -s $env:MUMU_ADB_SERIAL install -r -t $global:ApkDebug
}

function Start-OpenTV {
    adb -s $env:MUMU_ADB_SERIAL shell "am start -W -n $env:OPEN_TV_ACTIVITY"
}

function Stop-OpenTV {
    adb -s $env:MUMU_ADB_SERIAL shell "am force-stop $env:OPEN_TV_APP_ID"
}

# Reinstall + relaunch, optionally clearing app data first.
function Reinstall-OpenTV {
    param([switch]$Wipe)
    if ($Wipe) { adb -s $env:MUMU_ADB_SERIAL shell "pm clear $env:OPEN_TV_APP_ID" }
    Install-Debug
    Stop-OpenTV
    Start-OpenTV
}

function Get-OpenTVLog {
    param([switch]$Crash, [switch]$Clear)
    if ($Clear) { adb -s $env:MUMU_ADB_SERIAL logcat -c }
    if ($Crash) {
        adb -s $env:MUMU_ADB_SERIAL logcat -d -b crash
    } else {
        $procId = (adb -s $env:MUMU_ADB_SERIAL shell pidof $env:OPEN_TV_APP_ID).Trim()
        if (-not $procId) { Write-Warning "OpenTV 未运行"; return }
        adb -s $env:MUMU_ADB_SERIAL logcat -d -v time "--pid=$procId"
    }
}

function Watch-OpenTVLog {
    adb -s $env:MUMU_ADB_SERIAL logcat -v time "AndroidRuntime:E" "System.err:W" "OpenTV:V" "*:S"
}

function Save-Screenshot {
    param([string]$Path = "E:\project\OpenTV\.debug\shot.png")
    New-Item -ItemType Directory -Force -Path (Split-Path $Path) | Out-Null
    adb -s $env:MUMU_ADB_SERIAL exec-out screencap -p > $Path
    Get-Item $Path | Select-Object FullName, Length
}

# Send a D-pad / media key to the emulator: up down left right center back
function Send-Key {
    param([Parameter(Mandatory)][ValidateSet('up','down','left','right','center','back','home','menu','playpause','rewind','fastforward')][string]$Key)
    $map = @{
        up = 19; down = 20; left = 21; right = 22; center = 23
        back = 4; home = 3; menu = 82
        playpause = 85; rewind = 89; fastforward = 90
    }
    adb -s $env:MUMU_ADB_SERIAL shell "input keyevent $($map[$Key])"
}

Write-Host "OpenTV dev env ready | adb: $(adb version | Select-Object -First 1) | MuMu: $env:MUMU_ADB_SERIAL" -ForegroundColor Green
