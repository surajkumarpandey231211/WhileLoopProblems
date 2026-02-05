// Write a Java program to print the sum of all digits.
// Input:
// 4207065
// → Output:
// 24

public class PrintSumOfDigit {
    public static int sumOfDigit(int num){
        int n=num;
        int sum=0;
        while (n>0) {
            int lastDigit=n%10;
            sum=sum+lastDigit;
            n=n/10;
        }
        return sum;

    }
    public static void main(String[] args) {
        int num=234;
        System.out.println(sumOfDigit(num));
    }
    
}
