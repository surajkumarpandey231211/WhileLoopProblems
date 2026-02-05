// Given an integer num, repeatedly add all its digits until the result has only one digit, and return it.
// Example 1:

// Input: num = 38
// Output: 2
// Explanation: The process is
// 38 --> 3 + 8 --> 11
// 11 --> 1 + 1 --> 2 
// Since 2 has only one digit, return it.
// Example 2:

// Input: num = 0
// Output: 0


public class SumOfDigitLogist {
    public static int sumOdDigit(int num){
        int n=num;
        while(n>9){
            int sum=0;
            while(n>0){
                int lastDigit=n%10;
                sum=sum+lastDigit;
                n=n/10;
            }
            n=sum;
        }
        return n;
        
    }
    public static void main(String[] args) {
        int n=38;
        System.out.println(sumOdDigit(n));
    }

    
}
