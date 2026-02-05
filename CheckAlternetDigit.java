// Design a method to check alternating digits.
// Input:
// 726352
// → Output:
// TRUE

public class CheckAlternetDigit {
    public static boolean isAlternateDigit(int n){
        int digit=n%10;
        n=n/10;
        while(n>0){
            int lastDigit=n%10;
            if(lastDigit %2==0 && digit%2==0 || lastDigit %2 !=0 && digit%2 !=0){
                return false;
            }
            digit=lastDigit;
            n=n/10;
        }
        return true;
    }
    public static void main(String[] args) {
        int n=726352;
        System.out.println(isAlternateDigit(n));
    }
}
