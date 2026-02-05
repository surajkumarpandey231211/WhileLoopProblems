// Number of Steps to Reduce a Number to Zero
// Input: num = 14
// Output: 6
// Explanation: 
// Step 1) 14 is even; divide by 2 and obtain 7. 
// Step 2) 7 is odd; subtract 1 and obtain 6.
// Step 3) 6 is even; divide by 2 and obtain 3. 
// Step 4) 3 is odd; subtract 1 and obtain 2. 
// Step 5) 2 is even; divide by 2 and obtain 1. 
// Step 6) 1 is odd; subtract 1 and obtain 0.

public class NumberOFStepsReducedToZero {
    public static int noOfSteps(int num){
        int n=num;
        int count1=0;
        while(n>0){
            if(n%2==0){
                n=n/2;
            }
            else{
                n=n-1;
            }
            count1++;
        }
        return count1;
    }
    public static void main(String[] args) {
        int num=14;
        System.out.println(noOfSteps(num));
    }
    
}
