// Print the Sum of Given series
// 1/1+1/2+1/3+............

public class SumOfSeries2 {
    public static double sunOfSeries1(int n){
        double sum=0;
        int i=1;
        while(i<=n){
            sum=sum+(1.0/i);
            i++;
        }
        return sum;
    }
    public static void main(String[] args) {
      int n=4;
      System.out.println(sunOfSeries1(n));
    }
}
