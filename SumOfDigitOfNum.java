// WAJP to print sum of digits of a given number.

public class SumOfDigitOfNum {
   public static int sumOfDigit(int num){
         int sum=0;
         int n=num;
         while(n>0){
          int lastDigit=n%10;
          sum=sum+lastDigit;
          n=n/10;
         }
         return sum;
   }
   public static void main(String[] args) {
    int num=122;
    int result=sumOfDigit(num);
    System.out.println(result);
   }
}
