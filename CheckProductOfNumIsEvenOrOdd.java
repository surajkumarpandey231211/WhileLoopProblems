// Write a Java program to check whether the product of digits is even or odd.
// Input:
// 9735
// → Output:945(9*7*3*5)
// Odd Product


public class CheckProductOfNumIsEvenOrOdd {
    public static void isEvenOdd(int num){
        int n=num;
        int product=1;
        while(n>0){
            int lastDigit=n%10;
            product=product*lastDigit;
            n=n/10;
        }
        if(product%2==0){
                System.out.println("Even Product..");
            }else{
                System.out.println("Odd Product..");
            }
    }
    public static void main(String[] args) {
        // int n=9735;
        int n=525;
        isEvenOdd(n);
    }
    
}
