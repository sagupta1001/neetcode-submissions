class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // 
        Map<Map<Character, Integer>, List<String>> res = new HashMap<>();
        for (String s : strs) {
            // int[] count = new int[26];
            HashMap<Character, Integer> count = new HashMap<>();
            for (char c : s.toCharArray()) {
                count.merge(c, 1, Integer::sum);
            }
            res.putIfAbsent(count, new ArrayList<>());
            res.get(count).add(s);
        }
        return new ArrayList<>(res.values());
    }
}
