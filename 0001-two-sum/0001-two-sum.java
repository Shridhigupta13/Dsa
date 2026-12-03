class Solution {
    public int[] twoSum(int[] nums, int target) {
       int n = nums.length;
       int firstidx = -1;
       int secondix = -1;
       for(int i=0; i<n; i++){
        for(int j=i+1; j<n; j++){
            if(nums[i]+nums[j] == target){
                firstidx = i;
                secondix = j;
                break;
            }
         }
       }
       int [] dp = new int[2];
       dp[0] = firstidx;
       dp[1] = secondix; 
       return dp;
    }
}