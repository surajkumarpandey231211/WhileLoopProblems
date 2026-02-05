// WAJP to print the nth term of Fibonacci series.
// Example:
// i/p: 7
// →
// o/p: 13


public class PrintNthFiboNum {
    public static void main(String[] args) {
        int n=13;
        int i=1;
        int n1=0; 
        int index=7;
        int n2=1;int n3=0;
        if(index==1){
            System.out.println(n1);
            return;
        }
        while (i<index){
            n3=n1+n2;
            n1=n2;
            n2=n3;
            i++;

        }
       
       System.out.println(n3);  
    }
}
