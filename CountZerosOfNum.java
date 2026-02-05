// Write a Java program to count how many 0s are present in a number.
// Input:
// 430700005
// → Output:
// 2

public class CountZerosOfNum {
   public static int countZeros(int num){
    int n=num;
    int count=0;
    while(n>0){
        int lastDigit=n%10;
        if(lastDigit==0){
            count++;
        }
        n=n/10;
    }
    return count;
   }
   public static void main(String[] args) {
    int num=430705000;
    System.out.println(countZeros(num));
   }
}
