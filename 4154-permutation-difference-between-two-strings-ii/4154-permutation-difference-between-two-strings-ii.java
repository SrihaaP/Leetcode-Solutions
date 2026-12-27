class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        char[] sc = s.toCharArray();
        char[] tc = t.toCharArray();
        int[] count = new int[26];
        for (int i = 0; i < n; i++) {
            count[sc[i] - 'a']++;
        }
        int[] offset = new int[26];
        for (int c = 1; c < 26; c++) {
            offset[c] = offset[c - 1] + count[c - 1];
        }
        int[] posS = new int[n];
        int[] writePtr = offset.clone();
        for (int i = 0; i < n; i++) {
            int c = sc[i] - 'a';
            posS[writePtr[c]++] = i;
        }
        long totalDiff = 0;
        for (int j = 0; j < n; j++) {
            int c = tc[j] - 'a';
            int i = posS[offset[c]++];
            totalDiff += Math.abs(i - j);
        }
        return totalDiff;
    }
}