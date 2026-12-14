class Solution {
    public boolean isAnagram(String s, String t) {
        // they will have the frequency of chars to be same

        // so we use a hash map

        HashMap<Character, Integer> charToFreq = new HashMap<>();
        for (char c : s.toCharArray()) {
            charToFreq.compute(c, (k,v) -> (v == null) ? 1 : v + 1);
        }

        for (char c : t.toCharArray()) {
            if (!charToFreq.containsKey(c)) return false;
            charToFreq.computeIfPresent(c, (k,v) -> (v <= 1 ? null : v-1));
        }

        return charToFreq.size() == 0;
    }
}
