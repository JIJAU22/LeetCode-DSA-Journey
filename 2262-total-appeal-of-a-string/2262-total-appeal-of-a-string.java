class Solution {
    public long appealSum(String s) {
long currentAppeal = 0;
        long ans = 0;
        int last[] = new int[26];
        Arrays.fill(last , -1);
        for (int i = 0 ; i < s.length() ; i++){
            int index = s.charAt(i) - 'a';
            currentAppeal =  currentAppeal + i - last[index];
            ans = ans+ currentAppeal;
            last[index] = i;
        }
        return ans;
    }
}