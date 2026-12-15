class Solution {
    public int[] twoSum(int[] nums, int target) {
        // we should store the num to index in a hash map
        // as we iterate through the array

        // {4: 1, 5: 2}

        HashMap<Integer, Integer> numToIndex = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (numToIndex.containsKey(target - nums[i])) {
                return new int[]{numToIndex.get(target-nums[i]), i};
            }
            numToIndex.put(nums[i], i);
        }

        throw new Error("not found");
    }
}
