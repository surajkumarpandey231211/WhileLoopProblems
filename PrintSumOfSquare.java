// Print sum of square of all natural number
// 1^2+2^2+3^2+.............

public class PrintSumOfSquare {
    public static int sumOfSquare(int n){
        int i=1;
        int sum=0;
        while(i<=n){
          sum=sum+(i*i);
          i++;
        }
        return sum;
    }
    public static void main(String[] args) {
        int n=4;
       int reslt=sumOfSquare(n);
       System.out.println(reslt);
    }
}
