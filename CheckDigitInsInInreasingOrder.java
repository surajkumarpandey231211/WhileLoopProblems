// Design a method to check digits are in increasing order.
// Input:
// 2568
// → Output:
// TRUE

public class CheckDigitInsInInreasingOrder {
    public static boolean isIncreasing(int num){
        int n=num;
        int digit=10;
        
        while(n>0){
            int lastDigit=n%10;
            if(lastDigit>=digit){
                return false;
            }
            digit=lastDigit;
            n=n/10;
        }
        return true;
    }
    public static void main(String[] args) {
        int num=124856;
        System.out.println(isIncreasing(num));
    }
}
