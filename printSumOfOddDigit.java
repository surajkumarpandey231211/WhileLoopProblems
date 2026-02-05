// Write a Java program to print the sum of odd digits.
// Input:
// 42763
// → Output:
// 10

public class printSumOfOddDigit {
    public static int sumOfOddDigit(int num){
        int n=num;
        int sum=0;
        while(n>0){
            int lastDigit=n%10;
            if(lastDigit%2 !=0){
                sum=sum+lastDigit;
            }
            n=n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        int n=427633;
        System.out.println(sumOfOddDigit(n));
    }
    
}
