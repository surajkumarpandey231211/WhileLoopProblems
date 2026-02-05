// WAJP to print all the even numbers from 1 to 100 using while loop.
import java.util.Scanner;
public class EvenNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n=sc.nextInt();
        int i=1;
        while(i<=n){
            if(i%2==0){
                System.out.print(i+" ");
            }
            i++;
        }
    }
}
