// WAJP to print sum of all even numbers from 1 to 100
// 2 + 4 + 6 + … + 100

public class SumOfEvenNum {
    public static int evenSum(int n){
        int sum=0;
        int i=1;
        while(i<=n){
            if(i%2==0){
              sum=sum+i;
            }
        i++;
        }
        return sum;

    }
    public static void main(String[] args) {
        int n=100;
        System.out.println(evenSum(n));
    }
     
}