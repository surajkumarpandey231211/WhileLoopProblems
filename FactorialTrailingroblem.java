// Factorial Trailing Zeroes,count
// 1200 → 2 trailing zeros
// 500 → 2 trailing zeros
// 100 → 2 trailing zeros
// 1050 → 1 trailing zero

public class FactorialTrailingroblem {
    public static int countTrailingZeroes(int n) {
        int count = 0;
        while (n > 0) {
            n = n / 5;
            count = count + n;
        }
        return count;
    }
    public static void main(String[] args) {
        // int n=3;
        // int n=0;
        int n=5;

        System.out.println(countTrailingZeroes(n));
    }
}
