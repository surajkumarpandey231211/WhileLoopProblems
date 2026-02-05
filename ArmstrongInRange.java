// WAJP to print all Armstrong numbers between 1 and n.

public class ArmstrongInRange {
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
    public static boolean isArmstrong(int num){
        int n=num;
        int sum=0;
        int count=countDigit(n);
        while (n>0){
            int lastDigit=n%10;
            sum=sum+(int)Math.pow(lastDigit, count);
           n=n/10;
        }
        return sum==num;
    }
    public static void main(String[] args) {
        int num=1000;
        for(int i=0; i<=num; i++){
            if(isArmstrong(i)){
                System.out.println(i);
            }

        }
    }
}
