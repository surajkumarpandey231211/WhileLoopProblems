// WAJP to print product of digits of a number./

public class ProductOfDigit {
    public static int prodDigit(int num){
        int n=num;
        int prod=1;
       while(n>0){
        int lastDigit=n%10;
        prod=prod*lastDigit;
        n=n/10;
       }
       return prod;
    }
    public static void main(String[] args) {
        int num=432;
        int result=prodDigit(num);
        System.out.println(result);
    }
}
