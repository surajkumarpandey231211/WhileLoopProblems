// Number of 1 Bits 
// Input: n = 11
// Output: 3
// Explanation:
// The input binary string 1011 has a total of three set bits.

public class NumberOfOneBit {
    public static int returnNoOfBits(int num){
        int n=num;
        int count=0;
        while(n>0){
            int remainder=n%2;
            if(remainder==1){
                count++;
            }
            n=n/2;
        }
        return count;
    }
    public static void main(String[] args) {
        // int num=11;
        int num=20;
        System.out.println(returnNoOfBits(num));
    }
    
}
