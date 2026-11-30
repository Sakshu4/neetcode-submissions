class Solution {
    public boolean checkInclusion(String s1, String s2) {
  if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] s2Count = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            s1Count[s1.charAt(i) - 'a']++;
            s2Count[s2.charAt(i) - 'a']++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Count[i] == s2Count[i]) {
                matches++;
            }
        }

        int l = 0;
        for (int r = s1.length(); r < s2.length(); r++) {
            if (matches == 26) {
                return true;
            }

            int rightIdx = s2.charAt(r) - 'a';
            s2Count[rightIdx]++;
            if (s1Count[rightIdx] == s2Count[rightIdx]) {
                matches++;
            } else if (s1Count[rightIdx] + 1 == s2Count[rightIdx]) {
                matches--;
            }

            int leftIdx = s2.charAt(l) - 'a';
            s2Count[leftIdx]--;
            if (s1Count[leftIdx] == s2Count[leftIdx]) {
                matches++;
            } else if (s1Count[leftIdx] - 1 == s2Count[leftIdx]) {
                matches--;
            }
            l++;
        }

        return matches == 26;
    }
}