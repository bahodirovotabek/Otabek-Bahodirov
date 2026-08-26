package com.example.util

object UzbekTransliterator {

    private val latinToCyrillicRules = listOf(
        "oʻ" to "ў", "o'" to "ў", "o`" to "ў", "Oʻ" to "Ў", "O'" to "Ў", "O`" to "Ў",
        "gʻ" to "ғ", "g'" to "ғ", "g`" to "ғ", "Gʻ" to "Ғ", "G'" to "Ғ", "G`" to "Ғ",
        "sh" to "ш", "Sh" to "Ш", "SH" to "Ш",
        "ch" to "ч", "Ch" to "Ч", "CH" to "Ч",
        "yo" to "ё", "Yo" to "Ё", "YO" to "Ё",
        "yu" to "ю", "Yu" to "Ю", "YU" to "Ю",
        "ya" to "я", "Ya" to "Я", "YA" to "Я",
        "ye" to "е", "Ye" to "Е", "YE" to "Е",
        "ts" to "ц", "Ts" to "Ц", "TS" to "Ц",
        "a" to "а", "A" to "А",
        "b" to "б", "B" to "Б",
        "d" to "д", "D" to "Д",
        "e" to "е", "E" to "Е",
        "f" to "ф", "F" to "Ф",
        "g" to "г", "G" to "Г",
        "h" to "ҳ", "H" to "Ҳ",
        "i" to "и", "I" to "И",
        "j" to "ж", "J" to "Ж",
        "k" to "к", "K" to "К",
        "l" to "л", "L" to "Л",
        "m" to "м", "M" to "М",
        "n" to "н", "N" to "Н",
        "o" to "о", "O" to "О",
        "p" to "п", "P" to "П",
        "q" to "қ", "Q" to "Қ",
        "r" to "р", "R" to "Р",
        "s" to "с", "S" to "С",
        "t" to "т", "T" to "Т",
        "u" to "у", "U" to "У",
        "v" to "v", "V" to "В", "v" to "в",
        "x" to "х", "X" to "Х",
        "y" to "й", "Y" to "Й",
        "z" to "з", "Z" to "З"
    )

    private val cyrillicToLatinRules = listOf(
        "ў" to "o'", "Ў" to "O'",
        "ғ" to "g'", "Ғ" to "G'",
        "қ" to "q", "Қ" to "Q",
        "ҳ" to "h", "Ҳ" to "H",
        "ш" to "sh", "Ш" to "Sh",
        "ч" to "ch", "Ч" to "Ch",
        "ё" to "yo", "Ё" to "Yo",
        "ю" to "yu", "Ю" to "Yu",
        "я" to "ya", "Я" to "Ya",
        "ц" to "ts", "Ц" to "Ts",
        "щ" to "sh", "Щ" to "Sh",
        "ъ" to "'", "Ъ" to "'",
        "ь" to "", "Ь" to "",
        "э" to "e", "Э" to "E",
        "а" to "a", "А" to "A",
        "б" to "b", "Б" to "B",
        "в" to "v", "В" to "V",
        "г" to "g", "Г" to "G",
        "д" to "d", "Д" to "D",
        "е" to "e", "Е" to "E",
        "ж" to "j", "Ж" to "J",
        "з" to "z", "З" to "Z",
        "и" to "i", "И" to "I",
        "й" to "y", "Й" to "Y",
        "к" to "k", "К" to "K",
        "л" to "l", "Л" to "L",
        "м" to "m", "М" to "M",
        "н" to "n", "Н" to "N",
        "о" to "o", "О" to "O",
        "п" to "p", "П" to "P",
        "р" to "r", "Р" to "R",
        "с" to "s", "С" to "S",
        "т" to "t", "Т" to "T",
        "у" to "u", "У" to "U",
        "ф" to "f", "Ф" to "F",
        "х" to "x", "Х" to "X",
        "ы" to "i", "Ы" to "I"
    )

    fun toCyrillic(latinText: String): String {
        var result = latinText
        for ((latin, cyrillic) in latinToCyrillicRules) {
            result = result.replace(latin, cyrillic)
        }
        return result
    }

    fun toLatin(cyrillicText: String): String {
        var result = cyrillicText
        for ((cyrillic, latin) in cyrillicToLatinRules) {
            result = result.replace(cyrillic, latin)
        }
        return result
    }

    fun isCyrillic(text: String): Boolean {
        return text.any { it in '\u0400'..'\u04FF' }
    }
}
