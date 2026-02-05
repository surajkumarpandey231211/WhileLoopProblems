// Write a Java program to check whether a number is Palindrome.
// Input:
// 34843

public class CheckNumIsPalindromeOrNot {
    public static void reversNum(int num){
        int n=num;
        int rev=0;
        while(n>0){
            int lastDigit=n%10;
            rev=rev*10+lastDigit;
            n=n/10;
        }
        if(rev==num){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
    public static void main(String[] args) {
        // int num=34843;
        int num=1234;
        reversNum(num);
    }
    
}
