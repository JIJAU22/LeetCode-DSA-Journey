class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        List<Boolean> status = new ArrayList<>(Collections.nCopies(101, false));
        for(int i = 0 ; i < bulbs.size() ; i++){
            if(status.get(bulbs.get(i))){
                status.set(bulbs.get(i) , false);
            }else{
                status.set(bulbs.get(i) , true);


            }
        }
        for(int i = 0 ; i < status.size() ;i ++){
            if(status.get(i)){
                ans.add(i);
            }

        }
        return ans;
    }
}