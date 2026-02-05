// WAJP to check whether a number is a prime number or not.

public class CheckNumIsPrime {
    public static void main(String[] args) {
        int n=16;
        if(n<=1){
            System.out.println("Not a prime num");
            return;
        }
        int i=1; 
        int count=0;
        while(i<=n){
            if(n%i==0){
                count++;
            }
            i++;
        }
        if(count==2){
            System.out.println("Num is prime");
        }
        else{
            System.out.println("Num is not prime");
        }
    }
}
