class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        for (int i = 0 ; i < nums.length ; i++){
            int small = Integer.MAX_VALUE;
            int large = Integer.MIN_VALUE;
            for (int j = i ; j < nums.length ; j++){
                    if(nums[j] < small){
                        small = nums[j];
                    }
                    if(nums[j] > large){
                        large = nums[j];
                    }
                    ans = ans + (large - small);
                }
                System.out.println();
            }
        return ans;
    }
}