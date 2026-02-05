// Write a Java program to count total digits in a number.
// Input:
// 43705
// → Output:
// 5


public class CountDigitOfNum {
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
    public static void main(String[] args) {
        int n=43705;
        int countOfDigit=countDigit(n);
        System.out.println(countOfDigit);
    }
    
}
