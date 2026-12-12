class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long bound = 100_000L;

        long cand1 = (long) nums[n - 1] * nums[n - 2] * bound;
        long cand2 = (long) nums[0] * nums[1] * bound;
        long cand3 = (long) nums[0] * nums[n - 1] * (-bound);

        return Math.max(cand1, Math.max(cand2, cand3));
    }
}