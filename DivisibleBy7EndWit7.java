// WAJP to print and count all the numbers from 1 to 100 which are divisible by 7 OR end with 7.

public class DivisibleBy7EndWit7 {
    public static void main(String[] args) {
        int n=100;
        int i=1;
        int count=0;
        while(i<=n){
            if(i%7==0 && i%10==7){
                System.out.print(i+" ");
                count++;
            }
            i++;
        }
        System.out.println(count);
    }
}
