class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.isEmpty() || s.length() < 1 || s.length() > 1000)
			return "";

		int start = 0;
		int end = 1;
		for (int i = 0; i < s.length(); i++) {
			int left = i;
			int right = i;
			while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
				if (right - left + 1 > end - start) {
					start = left;
					end = right + 1;
				}
				left--;
				right++;
			}
            left = i;
			right = i + 1;

			while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
				if (right - left + 1 > end - start) {
					start = left;
					end = right + 1;
				}
				left--;
				right++;
			}

		}
		return s.substring(start, end);

    }
}