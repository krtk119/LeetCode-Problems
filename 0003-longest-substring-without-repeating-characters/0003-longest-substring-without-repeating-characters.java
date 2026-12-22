class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty())
			return 0;
		Map<Character, Integer> seen = new HashMap<>();

		int length = 0;
		int left = 0;
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (seen.containsKey(c) && seen.get(c) >= left) {
				left = seen.get(c) + 1;
			}
			seen.put(c, i);
			length = Math.max(length, i - left + 1);
		}
		return length;

    }
}