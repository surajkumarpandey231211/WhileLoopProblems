// Write a Java program to print factorial of each digit.
// Input:
// 42065

public class FactorialOfEachDigit {
    public static void factOfDigit(int num){
        int n=num;
        
        while (n>0) {
            int lastDigit=n%10;
            int i=1;
            int fact=1;
            while(i<=lastDigit){
                fact=fact*i;
                i++;
            }
            System.out.print(fact+" ");
            n=n/10;  
        }
    }
    public static void main(String[] args) {
        int n=2512;
        factOfDigit(n);

    }
}
