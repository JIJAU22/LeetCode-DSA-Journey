class Solution {
    public int addDigits(int num) {
        
        while(num >= 10){
            num = sum(num);
        }
        return num;
    }
    public static int sum(int Num){
        int sum = 0;
        while(Num != 0){
            sum = sum + Num % 10;
            Num = Num / 10;
        }
        return sum;
    }
}