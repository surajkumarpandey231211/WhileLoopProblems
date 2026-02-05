// WAJP to count digits in a given number.

public class CountTheDigitOfNum {
    public static int countDigit(int num){
        int n=num;
        int count=0;
       while(n>0){
        int lastDigit=n%10;
        count++;
        n=n/10;
       }
       return count;
    }
    public static void main(String[] args) {
        int num=126765543;
        int result=countDigit(num);
        System.out.println(result);
    }
}
