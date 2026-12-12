class Solution {
    public long maxProduct(int[] nums) {
        long a = 0;
        long b = 0;
        for (int x : nums) {
            long v = Math.abs((long) x);
            if (v > a) {
                b = a;
                a = v;
            } else if (v > b) {
                b = v;
            }
        }
        return a * b * 100000L;
    }
}