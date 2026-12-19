
class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) return false;

        int[] s1Count = new int[26];
        int[] s2Count = new int[26];

        // Store frequency of characters in s1
        for (int i = 0; i < n; i++) {
            s1Count[s1.charAt(i) - 'a']++;
            s2Count[s2.charAt(i) - 'a']++;
        }

        // Check the first window
        if (Arrays.equals(s1Count, s2Count)) {
            return true;
        }

        // Slide the window
        for (int i = n; i < m; i++) {

            // Add the new character
            s2Count[s2.charAt(i) - 'a']++;

            // Remove the character leaving the window
            s2Count[s2.charAt(i - n) - 'a']--;

            if (Arrays.equals(s1Count, s2Count)) {
                return true;
            }
        }

        return false;
    }
}

