// WAJP to print sum of squares of digits of a number.

public class SumOfSquareDigit {
    public static int sumOfSqure(int num){
        int n=num;
        int sum=0;
        while (n>0) {
           int lastDigit=n%10;
           int sqr=lastDigit*lastDigit;
           sum=sum+sqr;
           n=n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        int num=132;
        int result=sumOfSqure(num);
        System.out.println(result);
    }
}
