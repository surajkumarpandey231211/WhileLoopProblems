// Write a Java program to take user input and print each digit of the number one by one.
// Input:
// 43705
// → Output:
// 5 0 7 3 4

public class PrintEachDigitOfNum {

    public static void eachdigit(int num){
        int n=num;
        while(n>0){
            int lastDigit=n%10;
            System.out.print(lastDigit+" ");
            n=n/10;
        }

    }
    public static void main(String[] args) {
        int num=43705;
        eachdigit(num);
    }
    
}
