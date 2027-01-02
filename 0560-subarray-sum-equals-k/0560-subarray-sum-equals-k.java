class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int currSum = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0, 1);
        for(int i = 0 ; i < nums.length ; i++){
            currSum = currSum + nums[i];
            int rem = currSum - k;
            if(map.containsKey(rem)){
                count += map.get(rem);
            }
                map.put(currSum, map.getOrDefault(currSum, 0) + 1);
            
        }
        return count;
    }
}