class Solution {
    public long maxProduct(int[] nums) {
        int t=0;
        if (nums.length == 3) {
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == 0)
                    t++;
            }
         }
            if (t >= 2)
                return 0;
            Arrays.sort(nums);
            long a = (long) nums[0] * nums[nums.length - 1] * -100000L;
        long b = (long) nums[nums.length - 2] * nums[nums.length - 1] * 100000L;
        long c = (long) nums[0] * nums[1] * 100000L;
        return Math.max(c, Math.max(a, b));
    }
}