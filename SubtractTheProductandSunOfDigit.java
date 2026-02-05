// Subtract the Product and Sum of Digits of an Integer
// Input: n = 234
// Output: 15 
// Explanation: 
// Product of digits = 2 * 3 * 4 = 24 
// Sum of digits = 2 + 3 + 4 = 9 
// Result = 24 - 9 = 15

public class SubtractTheProductandSunOfDigit {
    public static int returnDiffProdAndSum(int num){
        int n=num;
        int sum=0;
        int product=1;
        while(n>0){
            int lastDigit=n%10;
            sum=sum+lastDigit;
            product=product*lastDigit;
            n=n/10;
        }
        return product-sum;
    }
    public static void main(String[] args) {
        // int num=234;
        int num=4421;
        int result=returnDiffProdAndSum(num);
        System.out.println(result);
    }
    
}
