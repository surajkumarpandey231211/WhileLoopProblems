// WAJP to accept a number and print its factorial
// Example:
// 6! = 720

import java.util.Scanner;
public class PrintFactorialOfNum {
    public static int fact(int num){
        int i=1;
        int fact=1;

        while (i<=num){
            fact=fact*i;
            i++;
        }
        return fact;
            
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num=sc.nextInt();
        System.out.println("Factorial of num is: "+fact(num));
    }

}
