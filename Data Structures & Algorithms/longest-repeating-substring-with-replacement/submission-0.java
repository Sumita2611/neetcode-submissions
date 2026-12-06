class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];

        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            // Add current character to window
            freq[ch - 'A']++;

            // Maximum frequency in window
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            // If replacements required exceed k
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            // Update longest valid window
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
