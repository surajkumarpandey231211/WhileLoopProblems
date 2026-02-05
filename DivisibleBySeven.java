// WAJP to print and count all the numbers from 1 to 100 which are divisible by 7.
public class DivisibleBySeven {
    public static void main(String[] args) {
        int n=100;
        int i=1;
        int count=0;
        while(i<=n){
            if(i%7==0){
                System.out.print(i+" ");
                count++;
            }
            i++;
        }
        System.out.println("Count of divosible by 7 is :"+count);
    }
}
