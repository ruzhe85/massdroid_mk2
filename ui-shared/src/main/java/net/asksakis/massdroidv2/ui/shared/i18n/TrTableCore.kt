package net.asksakis.massdroidv2.ui.shared.i18n

/**
 * 文案定义在 `:core` 里的界面文字。
 *
 * 首页分区标题、排序项、服务器选择提示都是 `core` 里的 Kotlin 字面量（`core` 不依赖 Compose，
 * 它们作为数据传到界面上），早先的抽取脚本只扫 app/atv/ui-shared，这一整类从来没进过词典 ——
 * 所以首页一直全英文。另外把 Music Assistant 官方那几个内置分区的英文名也收进来，
 * 服务端返回的行名是直接当标题显示的，词典命中就能翻。
 */
internal val zhCore: Map<String, String> = mapOf(
    // 首页分区标题（DiscoverSectionBuilder）
    "Genre Radio" to "流派电台",
    "Smart Playlists" to "智能播放列表",
    "Albums You Might Like" to "你可能会喜欢的专辑",
    "Artists You Might Like" to "你可能会喜欢的艺人",
    "Recent Favorite Albums" to "最近收藏的专辑",
    "Recent Favorite Tracks" to "最近收藏的曲目",
    "Explore Albums" to "探索专辑",
    "Explore Artists" to "探索艺人",

    // Music Assistant 自带的分区名（服务端返回的字符串，best-effort）
    "Recently played" to "最近播放",
    "Recently added" to "最近添加",
    "Recently played albums" to "最近播放的专辑",
    "Recently played tracks" to "最近播放的曲目",
    "Recently played artists" to "最近播放的艺人",
    "Recently added albums" to "最近添加的专辑",
    "Recently added tracks" to "最近添加的曲目",
    "Recently added artists" to "最近添加的艺人",
    "Random albums" to "随机专辑",
    "Random artists" to "随机艺人",
    "Random tracks" to "随机曲目",
    "In progress" to "播放中",
    "Favorites" to "收藏",
    "Favorite albums" to "收藏的专辑",
    "Favorite tracks" to "收藏的曲目",
    "Favorite artists" to "收藏的艺人",
    "Favorite playlists" to "收藏的播放列表",
    "Recommended albums" to "推荐专辑",
    "Recommended artists" to "推荐艺人",
    "Recommended playlists" to "推荐播放列表",
    "Recommended radio" to "推荐电台",
    "Discover" to "发现",
    "New albums" to "新专辑",
    "Top albums" to "热门专辑",
    "Top artists" to "热门艺人",
    "Top tracks" to "热门曲目",

    // 排序项（SortOption）
    "Name" to "名称",
    "Album Artist" to "专辑艺人",
    "Duration" to "时长",
    "Year" to "年份",
    "Recently Modified" to "最近修改",
    "Last Played" to "最近播放",
    "Most Played" to "播放最多",
    "Random" to "随机",

    // 服务器选择与其他 core 提示
    "Last used" to "上次使用",
    "Used before" to "曾使用过",
    "the locked player" to "已锁定的播放器",

    // 服务器地址校验与联网提示（core 里定义，界面上原样显示）
    "A player that is offline" to "离线的播放器",
    "Fading out..." to "正在淡出…",
    "Remove the space. An address has no spaces." to "去掉空格，地址里不能有空格。",
    "The port is a number from 1 to 65535." to "端口是 1 到 65535 之间的数字。",
    "This is not a valid server address." to "这不是有效的服务器地址。",
    "This server does not use https. Change https:// to http:// in the address." to
        "该服务器未使用 https，请把地址里的 https:// 改成 http://。",
    "Start the address with http:// or https://, or leave the scheme out." to
        "地址以 http:// 或 https:// 开头，也可以省略协议。",
    "No Music Assistant answers at this address. Check the address, and that this device is on your home network or VPN." to
        "该地址没有 Music Assistant 应答。请检查地址，并确认本机处于家庭网络或 VPN 中。",
    "This link works only on your home network. Set an External URL or Remote Access in Music Assistant so guests on mobile data can join." to
        "此链接只能在家里的局域网使用。请在 Music Assistant 中设置外部地址或远程访问，让使用移动数据的客人也能加入。",
    "The zip holds what you played, your players and rooms and your server address. Send it only to someone you trust." to
        "压缩包包含你的播放记录、播放器与房间，以及服务器地址。只发送给你信任的人。",
    "No tags written yet. Press and hold an album or a playlist in your library and choose Write NFC tag." to
        "还没有写入任何标签。在资料库中长按专辑或播放列表，选择「写入 NFC 标签」。",
    "Massorca Speaker" to "Massorca 音箱",
    "A server that requires a client certificate will refuse the connection until you select one again." to
        "要求客户端证书的服务器在重新选择证书之前会拒绝连接。",
    "Login" to "登录"
)
