class Solution {
    public long countSubarrays(int[] nums) {
        int n = nums.length;
        int[] ands = new int[65];
        int[] gcds = new int[65];
        int[] counts = new int[65];
        int size = 0;
        long totalSubarrays = 0;
        for (int num : nums) {
            int nextSize = 0;
            int[] nextAnds = new int[65];
            int[] nextGcds = new int[65];
            int[] nextCounts = new int[65];
            for (int i = 0; i < size; i++) {
                int newAnd = ands[i] & num;
                int newGcd = gcd(gcds[i], num);
                if (nextSize > 0 && nextAnds[nextSize - 1] == newAnd && nextGcds[nextSize - 1] == newGcd) {
                    nextCounts[nextSize - 1] += counts[i];
                } else {
                    nextAnds[nextSize] = newAnd;
                    nextGcds[nextSize] = newGcd;
                    nextCounts[nextSize] = counts[i];
                    nextSize++;
                }
            }
            if (nextSize > 0 && nextAnds[nextSize - 1] == num && nextGcds[nextSize - 1] == num) {
                nextCounts[nextSize - 1] += 1;
            } else {
                nextAnds[nextSize] = num;
                nextGcds[nextSize] = num;
                nextCounts[nextSize] = 1;
                nextSize++;
            }
            for (int i = 0; i < nextSize; i++) {
                if (nextAnds[i] == nextGcds[i]) {
                    totalSubarrays += nextCounts[i];
                }
            }
            ands = nextAnds;
            gcds = nextGcds;
            counts = nextCounts;
            size = nextSize;
        }
        return totalSubarrays;
    }
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}