// Write a Java program to print sum of factorials of digits.
// Input:
// 42065
// → Output:
// 867

public class SumOfFactorialEachDigit {
        public static int factorial(int n){
            int i=1;
            int fact=1; 
            while(i<=n){
                fact=fact*i;
                i++;
            }
            return fact;
        }  
    public static void main(String[] args) {
        int n=42065;
        int sum=0;
        while(n>0){
            int lastDigit=n%10;
            sum=sum+factorial(lastDigit);
            n=n/10;
        }
        System.out.println(sum);
    }
}
    

