class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int balance = 0;
        int psum = 0;
        int length  = 0;

        for(int i = 0 ; i < nums.length ; i++){
            balance += (nums[i] == 0) ? -1 : 1 ;
            if(map.containsKey(balance)){
                length = Math.max(length , i - map.get(balance));
            }
            else{
                map.put(balance, i);
            }
        }
        return length;
    }
}