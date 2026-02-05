// Write a Java program to check whether a number is a Strong Number.
// Input:
// 145
// Sum of factorials of its digits = the number itself
// 145
// 1! = 1
// 4! = 24
// 5! = 120
// Sum = 1 + 24 + 120 = 145 

public class StrongNum {
    public static int factorial(int n){
        int i=1;
        int fact=1;
        while(i<=n){
            fact=fact*i;
            i++;
        }
       return fact;
    }
    public static void strongNumber(int n){
        int num=n;
        int sum=0;
        while(num>0){
            int lastDigit=num%10;
            sum=sum+factorial(lastDigit);
            num=num/10;
        }
        if(sum==n){
            System.out.println("Strong num");
        }
        else{
            System.out.println("Not a strong num");
        }
    }
    public static void main(String[] args) {
        int n=145;
        strongNumber(n);
        
    }
    
}
