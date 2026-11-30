class Solution {
    public String minWindow(String s, String t) {
        
  if (t.length() > s.length()) {
            return "";
        }

        int[] needCount = new int[128];
        int need = 0;

        for (char c : t.toCharArray()) {
            if (needCount[c] == 0) {
                need++;
            }
            needCount[c]++;
        }

        int[] windowCount = new int[128];
        int have = 0;
        int l = 0;
        int minLen = Integer.MAX_VALUE;
        int minStart = 0;

        for (int r = 0; r < s.length(); r++) {
            char rightChar = s.charAt(r);
            windowCount[rightChar]++;

            if (needCount[rightChar] > 0 && windowCount[rightChar] == needCount[rightChar]) {
                have++;
            }

            while (have == need) {
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    minStart = l;
                }

                char leftChar = s.charAt(l);
                windowCount[leftChar]--;
                if (needCount[leftChar] > 0 && windowCount[leftChar] < needCount[leftChar]) {
                    have--;
                }
                l++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}