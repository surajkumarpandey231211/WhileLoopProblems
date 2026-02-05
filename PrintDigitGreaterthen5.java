// Write a Java program to print digits ≥ 5.
// Input:
// 43705
// → Output:
// 5 7

public class PrintDigitGreaterthen5 {
    public static void printGreaterThenFive(int num){
        int n=num;
        while(n>0){
            int lastDigit=n%10;
            if(lastDigit>=5){
                System.out.print(lastDigit+" ");
            }
            n=n/10;
        }
    }
    public static void main(String[] args) {
        int num=213756983;
        printGreaterThenFive(num);
    }
    
}
