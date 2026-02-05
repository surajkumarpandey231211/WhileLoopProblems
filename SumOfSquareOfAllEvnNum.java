// Sum of square of all even number
// 2^2+4^2+........

public class SumOfSquareOfAllEvnNum {
   public static int sunOfSquareOfEvenNumber(int n){
        int sum=0;
        int i=1;
        while(i<=n){
            if(i%2==0){
            sum=sum+(i*i);
            }
            i++;
        }
        return sum;
    }
    public static void main(String[] args) {
      int n=6;
      System.out.println(sunOfSquareOfEvenNumber(n));
    }
    
}
