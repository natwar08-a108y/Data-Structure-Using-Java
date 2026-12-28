public class Palindrome1 {
   static int rev(int n) {
        // sometimes you might need some additional variables in the argument
        // in that case, make another function
        int digits = (int)(Math.log10(n)) + 1;//Mathematical shortcut to find no. of digits
        return helper(n, digits); // Pass digits to helper function
    }

    private static int helper(int n, int digits) {
        if (n%10 == n) { // For unit digit if last digit is 1 or 2 or something else it is equal to itself
            return n; // return that n & stop recursion
        }
        int rem = n % 10;
        return rem * (int)(Math.pow(10, digits-1)) + helper(n/10, digits-1);
        // rem * (int)(Math.pow(10, digits-1)) Pushes to front & call the remaining digit from helper own helper(n/10, digits-1)
    }

    static boolean palin(int n) {
        return n == rev(n); // Checks the condition
    }

    public static void main(String[] args) {
        System.out.println(palin(67899876));
    }
}
