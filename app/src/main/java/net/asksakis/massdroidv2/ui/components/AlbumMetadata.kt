package net.asksakis.massdroidv2.ui.components

import net.asksakis.massdroidv2.ui.shared.i18n.tr

/**
 * 「专辑类型 · 年份」这一行副标题。
 *
 * 类型名是 Music Assistant 返回的原始英文（album / compilation / live…），而且可能是多值
 * （`album;compilation`），所以在这里统一翻成中文后再拼，避免卡片上一半中文一半英文。
 */
fun formatAlbumTypeYear(albumType: String?, year: Int?): String {
    val typeLabel = formatAlbumTypeLabel(albumType)
    return listOfNotNull(typeLabel, year?.toString()).joinToString(" \u00b7 ")
}

private fun formatAlbumTypeLabel(albumType: String?): String? {
    val normalized = albumType?.trim()?.lowercase()?.takeIf { it.isNotBlank() } ?: return null
    // Music Assistant 会用 `;` 拼接多个类型，比如 "album;compilation"。
    val labels = normalized
        .split(';', ',', '/')
        .map { it.trim() }
        .filter { it.isNotEmpty() }
        .map { albumTypeLabel(it) }
        .distinct()
    return labels.takeIf { it.isNotEmpty() }?.joinToString(" \u00b7 ")
}

private fun albumTypeLabel(raw: String): String = when (raw) {
    "album", "lp" -> "专辑"
    "single" -> "单曲"
    "ep", "e.p." -> "EP"
    "compilation" -> "合辑"
    "live" -> "现场"
    "soundtrack" -> "原声"
    "mixtape" -> "混音带"
    "demo" -> "小样"
    "bootleg" -> "私录"
    "remix" -> "混音"
    "spokenword", "spoken word" -> "有声朗读"
    "audiobook" -> "有声书"
    "djmix", "dj mix" -> "DJ 混音"
    else -> raw
        .replace('_', ' ')
        .replace('-', ' ')
        .split(' ')
        .filter { it.isNotBlank() }
        .joinToString(" ") { part -> if (part == "ep") "EP" else part.replaceFirstChar { it.uppercase() } }
        .ifBlank { raw }
        .tr()
}
