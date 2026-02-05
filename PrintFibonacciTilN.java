// WAJP to print all the terms of Fibonacci series up to n.
// Example:
// i/p: 7
// →
// o/p: 0 1 1 2 3 5 8 13

public class PrintFibonacciTilN {
   public static void main(String[] args) {
    int n=7;
    int i=0;
    int n1=0;
    int n2=1;

    // System.out.print(n1+" "+n2+" ");
    while(i<=n){
        System.out.print(n1+" ");
        int n3=n1+n2;
        // System.out.print(n3+" ");
        n1=n2;
        n2=n3;
       i++; 
    }
   } 
}
