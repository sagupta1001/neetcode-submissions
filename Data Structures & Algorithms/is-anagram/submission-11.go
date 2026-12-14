func isAnagram(s string, t string) bool {
	if len(s) != len(t) {
		return false
	}

	charToFreq  := make(map[rune]int)

	for _, c := range s {
		charToFreq[c]++
	}

	for _, c := range t {
		charToFreq[c]--
		if charToFreq[c] < 0 {
			return false
		}
	}

	return true
}
