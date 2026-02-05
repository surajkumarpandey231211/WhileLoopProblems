// Write a Java program to count number of binary bits of a number.
// Input:
// 20
// → Output:
// 5

public class CountBinaryDigitOfNum {
    public static int binaryBit(int num){
        int n=num;
        int rem=0;
        int count=0;
        while(n>0){
            int remainder=n%2;
            count++;
            rem=rem*10+remainder;
            n=n/2;
        }
        System.out.println(rem);
        return count;
    }
    public static void main(String[] args) {
        int num=20;
        System.out.println(binaryBit(num));

    }
}
