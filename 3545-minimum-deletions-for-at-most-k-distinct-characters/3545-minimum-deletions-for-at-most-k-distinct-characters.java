class Solution {
    public int minDeletion(String s, int k) {
        int ans = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++){
            if(map.containsKey(s.charAt(i))){
                map.put(s.charAt(i), map.get(s.charAt(i))+1);
            }
            else{
                map.put(s.charAt(i),1);
            }
        }
        
        if(map.size() <= k){
            return 0;
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int remove = list.size() - k;
         for (int i = 0 ;i < remove ; i++){
            ans = ans + list.get(i);
         }


        return ans;
    }
}