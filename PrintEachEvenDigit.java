// Write a Java program to print each even digit of the number.
// Input:
// 43705
// → Output:
// 0 4

public class PrintEachEvenDigit {
    public static void printEvenDigit(int num){
        int n=num;
        while(n>0){
            int lastDigit=n%10;
            if(lastDigit%2==0){
                System.out.print(lastDigit+" ");
            }
            n=n/10;
        }
    }
    public static void main(String[] args) {
        int num=43705;
        printEvenDigit(num);
    }
    
}
