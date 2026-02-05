// WAJP to print multiplication table of a given number.
// 2 * 1 = 2
// 2 * 2 = 4
import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter he number n: ");
        int n=sc.nextInt();
        for(int i=1; i<=10;i++){
            System.out.println(n+" * "+ i + " = " + n*i);
        }
    }
}
