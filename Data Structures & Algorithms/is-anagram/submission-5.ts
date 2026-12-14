class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s: string, t: string): boolean {
        if (s.length !== t.length) return false

        const charToFreq = new Map<string, number>()

        for (const c of s) {
            charToFreq.set(c, (charToFreq.get(c) ?? 0) + 1)
        }

        for (const c of t) {
            if (charToFreq.set(c, (charToFreq.get(c) ?? 0) - 1).get(c) < 0) {
                return false
            }
        }

        return true
    }
}
