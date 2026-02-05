// Write a Java program to reverse a number.
// Input:
// 3745
// → Output:
// 5473

public class ReversTheNum {
    public static void reverseNum(int num){
        int n=num;
        while(n>0){
            int lastDigit=n%10;
            System.out.print(lastDigit);
            n=n/10;
        }

    }
    public static void main(String[] args) {
        int n=3745;
        reverseNum(n);
    }
}
