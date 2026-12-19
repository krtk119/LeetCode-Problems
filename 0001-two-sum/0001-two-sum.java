class Solution {
    public int[] twoSum(int[] nums, int target) {
    if (nums==null||nums.length<2) {
        return new int[] {-1, -1};
    }
    Map<Integer,Integer> seen = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        int complement = target - nums[i];
        if (seen.containsKey(complement)){
            return new int[] {seen.get(complement), i};
        }
        seen.put(nums[i], i);
    }
        return new int[] {-1, -1};
    }
}