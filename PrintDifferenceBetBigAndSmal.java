// Write a Java program to print the difference between biggest and smallest digit.
// Input:
// 42375
// → Output:
// 5

public class PrintDifferenceBetBigAndSmal {
    public static void printDifferenceBetweenBigSmall(int num){
        int n=num;
        int big=0;
        int smal=9;//Max single digit
        // We can also use two methode Biggest and smallest
        while(n>0){
            int lastDigit=n%10;
            if(lastDigit>big){
                big=lastDigit;
            }
            if(lastDigit<smal){
                smal=lastDigit;
            }
            n=n/10;
        }
        System.out.println(big-smal);
    }
    public static void main(String[] args) {
        int num=42375;
        printDifferenceBetweenBigSmall(num);
    }
}
