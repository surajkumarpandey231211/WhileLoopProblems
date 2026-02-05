// WAJP to check whether a number is an Armstrong number or not.
// Example:
//  153 it has 3 digits
// =1^3+5^3+3^3
// =153 it is Armstrong num

public class CheckArmstrongNum {
    public static int countDigit(int num){
        int n=num;
        int count=0;
        while(n>0){
            int lastDigit=n%10;
            count++;
            n=n/10;
        }
        return count;
    }
    public static boolean isArmstront(int num){
        int n=num;
        int sum=0;
        int count=countDigit(num);
        while (n>0){
            int lastDigit=n%10;
            sum=sum+(int) Math.pow(lastDigit,count);
            n=n/10;  
        }
        return num==sum;
    }
    public static void main(String[] args) {
        int num=153;
        System.out.println(isArmstront(num));
    }

}
