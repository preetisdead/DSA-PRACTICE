class Solution {
    public int longestOnes(int[] nums, int k) {
        int f[]=new int[2];
        int low=0,high=0,len=0,maxFreq=0;
        for(high=0;high<nums.length;high++){
            f[nums[high]]++;
            while((high-low+1)-f[1]>k){
              f[nums[low]]--;
              low++;
            }
            len=Math.max(high-low+1,len);
        }
        return len;

    }
}