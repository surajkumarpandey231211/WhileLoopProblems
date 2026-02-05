// Three Divisor Problem , A number which has 3 factors
// Example 4=1,2,4

public class ThreeDivisorProlem {
      public static boolean threeFactors(int num){
           int n=num;
           int count=0;
           int i=1;
        while(i<=n){
            if(n%i==0){
                count++;
            }
            i++;
        }
        return count==3;
      }

    public static void main(String[] args) {
        int num=4;
        System.out.println(threeFactors(num));
        
    }
    
}
