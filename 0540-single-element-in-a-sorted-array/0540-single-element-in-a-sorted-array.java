class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];

        for(int i=1; i<n-1; i++){
            int prev = i-1;
            int next = i+1;

            if((nums[i] != nums[prev])  && (nums[i] != nums[next])) return nums[i]; 
        }
        if(nums[0] != nums[1]) return nums[0];
        if(nums[n-1] != nums[n-2]) return nums[n-1];
        return -1;
    }
}