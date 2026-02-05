// WAJP to print and count factors of a number.
import java.util.Scanner;
public class PrintAndCountFactorOfNum {
    public static void printAndCountFactor(int num){
        int n=num;
        int count=0;
        int i=1;
        while (i<n){
            if(n%i==0){
                System.out.print(i+" ");
                count++;
            }
            i++;
        } 
        System.out.println("Count of factor: "+count); 
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("\n"+"Enter the number : ");
        int num=sc.nextInt();
        printAndCountFactor(num);
        
    }
}
