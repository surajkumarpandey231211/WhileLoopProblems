// Write a Java program to count number of 0 bits and 1 bits.

public class CountZeroAndOneBits {
    public static void countZeroAndOneBit(int num){
        int n=num;
         int countZero=0;
         int countOne=0;
         while(n>0){
            int remainder=n%2;
            if(remainder==1){
                countOne++;
            }
            else if(remainder==0){
                countZero++;
            }
            n=n/2;
         }
         System.out.println("Count of zero bits :"+countZero);
         System.out.println("Count of One bit :"+countOne);
    }
    public static void main(String[] args) {
        int num=2;
        countZeroAndOneBit(num);
    }
    

}
