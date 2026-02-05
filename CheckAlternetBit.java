// Binary Number with Alternating Bits 

import java.util.Scanner;

public class CheckAlternetBit {
    public static boolean isAlternetBit(int num){
        int n=num;
        int currentBt=n%2;
        n=n/2;
        while(n>0){
            int remainder=n%2;
            if(currentBt==remainder){
                return false;
            }
            currentBt=remainder;
           n=n/2;
           
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num=sc.nextInt();
        System.out.println(isAlternetBit(num));
    }
}
