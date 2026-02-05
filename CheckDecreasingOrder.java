// Design a method to check digits are in decreasing order.
// Input:
// 7652
// → Output:
// TRUE

public class CheckDecreasingOrder {

    public static boolean isDrcreasigOrder(int num){
        int n=num;
        int digit=-1;//smaller then all digits
        while(n>0){
            int lastDigit=n%10;
            if(lastDigit<=digit){
                return false;
            }
            digit=lastDigit;
            n=n/10;
        }
        return true;
    }
    public static void main(String[] args) {
        int num=7652;
        System.out.println(isDrcreasigOrder(num));
    }
}