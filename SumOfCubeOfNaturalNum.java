// Print sum of cube of all natural number
// 1^3+2^3+3^3+.............

public class SumOfCubeOfNaturalNum {
    public static int sunOfCubes(int n){
        int sum=0;
        int i=1;
        while(i<=n){
            sum=sum+(i*i*i);
            i++;
        }
        return sum;
    }
    public static void main(String[] args) {
      int n=3;
      System.out.println(sunOfCubes(n));
    }
}
    

