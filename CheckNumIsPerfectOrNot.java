// WAJP to check whether a number is a perfect number or not.
// Example: 6=1+2+3(sum of factor is equal to original num itself exclude)

import java.util.Scanner;

public class CheckNumIsPerfectOrNot {
    public static Boolean isPerfectNum(int num){
        int n=num;
        int sum=0;
        int i=1;
        while(i<n){
            if(n%i==0){
                sum=sum+i;
            }
            i++;
        }
        // System.out.println(sum);//Only testing purpose
        return num==sum;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num=sc.nextInt();
        System.out.println(isPerfectNum(num));

    }
}
