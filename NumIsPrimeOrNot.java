// WAJP to check whether a number is prime or not.
// WAJP to print all prime numbers between 1 and n.
// WAJP to count prime numbers between 1 and n.

public class NumIsPrimeOrNot {
    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        int i=2;
        while(i<=n/2){
            if(n%i==0){
                return false;
            }
            i++;
        }
        return true;
    }
    public static void main(String[] args) {
        int n=12;
        int count=0;
        for(int i=0; i<=n; i++){
            if(isPrime(i)){
             System.out.print(i+" ");
             count++;
            }
                
        }
        System.out.println("Count of prime number is: "+count);
    }
}

