// Given a positive integer n, return the smallest positive integer that is a multiple of both 2 and n.
// Example 1:

// Input: n = 5
// Output: 10
// Explanation: The smallest multiple of both 5 and 2 is 10.

// Example 2:
// Input: n = 6
// Output: 6
// Explanation: The smallest multiple of both 6 and 2 is 6. Note that a number is a multiple of itself.

public class SmallestMultipleOfNum {
    public static int twoFactr(int num){
        int n=num;
        int i=1;
        if(n%2==0){//My logic if even num direct return other wise Multily by 2 the perform logic
            return n;
        }
        while(i<=n){
            int newNum=n*2;
            if(newNum%2==0 && newNum%n==0){
                 return newNum;
            }
        }
        return n;

    }
    public static void main(String[] args) {
        int n=6;
        System.out.println(twoFactr(n));
        
    }
    
}
