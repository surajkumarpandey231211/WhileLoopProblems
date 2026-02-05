// WAJP to print all the factors of a number (number itself excluded). and also count
// Example:
// i/p: 28
// →
// o/p: 1 2 4 7 14

public class PrintFactorsOfNum {
    public static void main(String[] args) {
        int n=28;
        int i=1;
         int count=0;
        while(i<n){
            if(n%i==0){
                System.out.println(i);
                count++;
            }
            i++;
        }
        System.out.println("Count is: "+count);
    }
}
