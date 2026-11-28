package net.asksakis.massdroidv2.ui.shared.i18n

import java.util.Locale
import java.util.concurrent.ConcurrentHashMap

/**
 * English to Simplified Chinese lookup for the app's hard-coded UI text.
 *
 * Upstream keeps every user-facing string inline in Kotlin, so Android's resource system has
 * nothing to translate and `values-zh-rCN` cannot reach it. [Text] therefore translates where
 * the text is drawn: the tables below map the exact literals the app shows, and a literal that
 * is missing falls through as English. That keeps the localisation always shippable and lets it
 * grow without touching the screens themselves.
 *
 * Only Chinese is targeted, and only when the device is set to Chinese, so every other locale
 * sees the original text unchanged.
 */
object Tr {
    /** Null follows the device language; true or false pins the behaviour. */
    @Volatile
    var force: Boolean? = null

    private val cache = ConcurrentHashMap<String, String>(1024)

    private val tables: List<Map<String, String>> by lazy {
        listOf(zhCommon, zhNowPlaying, zhSettings, zhBrowse, zhExtra, zhWords, zhCore)
    }

    /**
     * Phrases that are built at runtime, so no exact literal exists to look up. Anchored and
     * deliberately narrow: a wrong rule rewrites content such as a track title.
     */
    private val rules: List<Pair<Regex, (MatchResult) -> String>> = listOf(
        Regex("^(\\d+) tracks?$") to { m -> "${m.groupValues[1]} 首曲目" },
        Regex("^(\\d+) albums?$") to { m -> "${m.groupValues[1]} 张专辑" },
        Regex("^(\\d+) artists?$") to { m -> "${m.groupValues[1]} 位艺人" },
        Regex("^(\\d+) plays?$") to { m -> "${m.groupValues[1]} 次播放" },
        Regex("^(\\d+) rooms?$") to { m -> "${m.groupValues[1]} 个房间" },
        Regex("^(\\d+) chapters?$") to { m -> "${m.groupValues[1]} 章" },
        Regex("^(\\d+) episodes?$") to { m -> "${m.groupValues[1]} 集" },
        Regex("^(\\d+) selected$") to { m -> "已选 ${m.groupValues[1]} 项" },
        Regex("^All (\\d+)$") to { m -> "全部 ${m.groupValues[1]} 项" },
        Regex("^(.+) left$") to { m -> "剩余 ${m.groupValues[1]}" },
        Regex("^(.+) ago$") to { m -> "${m.groupValues[1]} 前" },
        Regex("^Tuning into (.+) Radio$") to { m -> "正在调谐 ${m.groupValues[1]} 电台" },
        // 带插值的整句：字面量里拼了条目名，查表匹配不到，只能按模式换。
        Regex("^Remove \"(.+)\" from your library\\? This also removes any items it contains\\.$") to
            { m -> "从资料库移除「${m.groupValues[1]}」？其中的条目也会一并移除。" },
        Regex("^No queue on (.+)$") to { m -> "「${m.groupValues[1]}」上没有队列" }
    )

    fun enabled(): Boolean = force ?: Locale.getDefault().language.startsWith("zh")

    /** Returns the Chinese text for [text], or [text] itself when nothing is mapped. */
    fun of(text: String): String {
        if (text.isEmpty() || !enabled()) return text
        cache[text]?.let { return it }
        val translated = lookup(text) ?: return text
        cache[text] = translated
        return translated
    }

    private fun lookup(text: String): String? {
        for (table in tables) table[text]?.let { return it }
        for ((pattern, format) in rules) pattern.matchEntire(text)?.let { return format(it) }
        return null
    }
}
