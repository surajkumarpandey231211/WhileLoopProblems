// WAJP to reverse a given number.

public class ReverseTheNum {
    public static int reverseNum(int num){
        int n=num;
        int reverse=0;
        while(n>0){
            int lastDigit=n%10;
            reverse=reverse*10+lastDigit;
            n=n/10;
        }
        return reverse;
    }
    public static void main(String[] args) {
        int num=12;
        int result=reverseNum(num);
        System.out.println(result);
    }
}
