package net.asksakis.massdroidv2.domain.discover

import net.asksakis.massdroidv2.domain.recommendation.DiscoverSection

/**
 * 首页里由 app 自己画的分区。
 *
 * MA 的 home rows 由服务端保存顺序与显隐（`HomeRowSettingsRepository`），但这几个分区是 app
 * 现场算出来的，服务端不知道它们存在，所以顺序和显隐只能存在本机 —— 见
 * `SettingsRepository.homeSectionOrder` / `hiddenHomeSections`。
 *
 * 这些字符串同时是 DataStore 里的键，改名会让已保存的设置失效。
 */
object HomeSectionKeys {
    const val GENRE_RADIO = "genre_radio"
    const val SMART_PLAYLISTS = "smart_playlists"
    const val ALBUMS_YOU_MIGHT_LIKE = "albums_you_might_like"
    const val ARTISTS_YOU_MIGHT_LIKE = "artists_you_might_like"
    const val RECENT_FAVORITE_ALBUMS = "recent_favorite_albums"
    const val RECENT_FAVORITE_TRACKS = "recent_favorite_tracks"

    /** 默认顺序，与 `DiscoverSectionBuilder` 里原来的写死顺序一致。 */
    val DEFAULT_ORDER: List<String> = listOf(
        GENRE_RADIO,
        SMART_PLAYLISTS,
        ALBUMS_YOU_MIGHT_LIKE,
        ARTISTS_YOU_MIGHT_LIKE,
        RECENT_FAVORITE_ALBUMS,
        RECENT_FAVORITE_TRACKS,
    )

    /** 分区对应哪个键；不是 app 自己画的分区返回 null（那些归 MA 的 home rows 管）。 */
    fun of(section: DiscoverSection): String? = when (section) {
        is DiscoverSection.GenreRadioSection -> GENRE_RADIO
        is DiscoverSection.PlaylistSection ->
            if (section.title == AppSectionTitles.SMART_PLAYLISTS) SMART_PLAYLISTS else null
        is DiscoverSection.AlbumSection -> when (section.title) {
            AppSectionTitles.ALBUMS_YOU_MIGHT_LIKE -> ALBUMS_YOU_MIGHT_LIKE
            AppSectionTitles.RECENT_FAVORITE_ALBUMS -> RECENT_FAVORITE_ALBUMS
            else -> null
        }
        is DiscoverSection.ArtistSection ->
            if (section.title == AppSectionTitles.ARTISTS_YOU_MIGHT_LIKE) ARTISTS_YOU_MIGHT_LIKE else null
        is DiscoverSection.TrackSection ->
            if (section.title == AppSectionTitles.RECENT_FAVORITE_TRACKS) RECENT_FAVORITE_TRACKS else null
    }
}

/** app 自己画的分区的标题。分区靠标题认领键，所以标题改动要同步 [HomeSectionKeys.of]。 */
object AppSectionTitles {
    const val GENRE_RADIO = "Genre Radio"
    const val SMART_PLAYLISTS = "Smart Playlists"
    const val ALBUMS_YOU_MIGHT_LIKE = "Albums You Might Like"
    const val ARTISTS_YOU_MIGHT_LIKE = "Artists You Might Like"
    const val RECENT_FAVORITE_ALBUMS = "Recent Favorite Albums"
    const val RECENT_FAVORITE_TRACKS = "Recent Favorite Tracks"
}

/**
 * 按本机设置重排、过滤 app 自己的分区。MA 的 home rows 保持原位 —— 它们的顺序归服务端管。
 *
 * 未知的键（比如以后删掉的分区）留在末尾，不丢内容。
 */
fun applyHomeSectionLayout(
    sections: List<DiscoverSection>,
    order: List<String>,
    hidden: Set<String>,
): List<DiscoverSection> {
    if (sections.isEmpty()) return sections
    val appSections = sections.filter { HomeSectionKeys.of(it) != null }
    if (appSections.isEmpty()) return sections
    val rest = sections.filter { HomeSectionKeys.of(it) == null }

    val byKey = appSections.associateBy { HomeSectionKeys.of(it)!! }
    val ordered = order.mapNotNull { byKey[it] }.toMutableList()
    ordered += appSections.filterNot { section -> HomeSectionKeys.of(section)?.let { it in order } == true }

    return ordered.filterNot { section -> HomeSectionKeys.of(section)?.let { it in hidden } == true } + rest
}
