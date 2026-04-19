package com.example.morsecode.data

object MorseCode {
    val alphabet: Map<Char, String> = mapOf(
        'A' to ".-",   'B' to "-...", 'C' to "-.-.", 'D' to "-..",
        'E' to ".",    'F' to "..-.", 'G' to "--.",  'H' to "....",
        'I' to "..",   'J' to ".---", 'K' to "-.-",  'L' to ".-..",
        'M' to "--",   'N' to "-.",   'O' to "---",  'P' to ".--.",
        'Q' to "--.-", 'R' to ".-.",  'S' to "...",  'T' to "-",
        'U' to "..-",  'V' to "...-", 'W' to ".--",  'X' to "-..-",
        'Y' to "-.--", 'Z' to "--..",
        '0' to "-----", '1' to ".----", '2' to "..---", '3' to "...--",
        '4' to "....-", '5' to ".....", '6' to "-....", '7' to "--...",
        '8' to "---..", '9' to "----."
    )

    val allEntries: List<Map.Entry<Char, String>> = alphabet.entries.toList()

    fun toMorse(char: Char): String? = alphabet[char.uppercaseChar()]

    fun fromMorse(morse: String): Char? = alphabet.entries.find { it.value == morse }?.key

    fun textToMorse(text: String): String =
        text.uppercase().map { char ->
            if (char == ' ') "/" else alphabet[char] ?: ""
        }.filter { it.isNotEmpty() }.joinToString("  ")
}
