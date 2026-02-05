// WAJP to accept two numbers and print power of a to b
// Example:
// 6³ = 216,a=6,b=3

import java.util.Scanner;
public class PrintPowerOfNumAtoB {
    public static int powerOfAtoB(int a,int b){
        int i=1;
        int pow=1;
        while(i<=b){
            pow=pow*a;
            i++;
        }
        return pow;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value of a: ");
        int a=sc.nextInt();
        System.out.print("Enter the value of b: ");
        int b=sc.nextInt();
        int powerOfNum=powerOfAtoB(a, b);
        System.out.println("Power of a to b is : "+powerOfNum);
        
    }
}
