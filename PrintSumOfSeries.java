// Print the Sum of Given series
// 1*2+2*3+3*4+............

public class PrintSumOfSeries {
    public static int sunOfSeries(int n){
        int sum=0;
        int i=1;
        while(i<=n){
            
            sum=sum+(i*(i+1));
            
            i++;
        }
        return sum;
    }
    public static void main(String[] args) {
      int n=3;
      System.out.println(sunOfSeries(n));
    }
    
}
