// WAJP to print sum of all natural numbers from 1 to 100
// 1 + 2 + 3 + … + 100

public class SumOfAllnaturalNum {
    public static int sunOfNatural(int n){
        int sum=0;
        int i=1;
        while(i<=n){
            sum=sum+i;
            i++;
        }
        return sum;
    }
    public static void main(String[] args) {
      int n=5;
      System.out.println("Sum of natural num is: "+sunOfNatural(n));
    }
}
