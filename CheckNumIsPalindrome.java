// WAJP to check whether a number is palindrome or not.

public class CheckNumIsPalindrome {
    public static boolean isPalindrome(int num){
        int n=num;
        int reverse=0;
        while (n>0) {
            int lastDigit=n%10;
            reverse=reverse*10+lastDigit;
            n=n/10; 
        }
        if(reverse==num){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        int num=121;
        System.out.println(isPalindrome(num));
        //==============================================================
        // for(int i=1; i<=50; i++){
        //     if(isPalindrome(i)){
        //         System.out.println(i);
        //     }
        // }
        //===============================================================

    }
}
