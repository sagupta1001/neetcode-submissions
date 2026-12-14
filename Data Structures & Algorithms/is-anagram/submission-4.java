class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        // they will have the frequency of chars to be same

        // so we use a hash map

        HashMap<Character, Integer> charToFreq = new HashMap<>();
        for (char c : s.toCharArray()) {
            charToFreq.merge(c, 1, Integer::sum);
        }

        for (char c : t.toCharArray()) {
            if (charToFreq.merge(c, -1, Integer::sum) < 0) {
                return false;
            }
        }

        return true;
    }
}
