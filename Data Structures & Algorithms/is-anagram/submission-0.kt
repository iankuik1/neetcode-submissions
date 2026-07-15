class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if (s.length != t.length) return false

        val charMap = HashMap<Char, Int>(max(s.length, t.length))
        for (char in s) {
            charMap[char] = charMap.getOrDefault(char, 0) + 1

        }
        for (char in t) {
            charMap[char] = charMap.getOrDefault(char, 0) - 1
        }
        return charMap.values.all { it == 0 }
    }
}
