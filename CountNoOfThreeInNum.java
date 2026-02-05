// Write a Java program to count how many times digit 3 appears.
// Input:
// 4373533
// → Output:
// 4

public class CountNoOfThreeInNum {
    public static int countThree(int num){
        int n=num;
        int count=0;
        while(n>0){
            int lastDigit=n%10;
            if(lastDigit==3){
                count++;
            }
            n=n/10;

        }
        return count;
    }
    public static void main(String[] args) {
        int num=2133423693;
        System.out.println(countThree(num));
    }
    
}
