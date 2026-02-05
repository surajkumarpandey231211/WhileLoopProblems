// Write a Java program to print the biggest digit of a number.
// Input:
// 43705
// → Output:
// 7

public class PrintBiggestDigitOfNum {
    public static void printBiggest(int num){
        int n=num;
        int biggest=0;
        while(n>0){
            int lastDigit=n%10;
            if(lastDigit>biggest){
                biggest=lastDigit;
            }
            n=n/10;
        }
        System.out.println(biggest);
    }
    public static void main(String[] args) {
        int num=43705;
        printBiggest(num);
    }
    
}
