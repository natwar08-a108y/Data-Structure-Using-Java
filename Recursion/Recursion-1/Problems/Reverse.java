public class Reverse {
    static int sum = 0; // global variable
        public static void main(String[] args) {
        //System.out.println(rev2(1234));
        rev1(123490);
        System.out.println(sum); 
    }

    static void rev1(int n) {
        if (n == 0) {
            return; //if n becomes zero by continuos division by 10 return   
        }
        int rem = n % 10;
        sum = sum * 10 + rem;
        rev1(n/10);
    }

    static int rev2(int n) {
        // sometimes you might need some additional variables in the argument
        // in that case, make another function
        int digits = (int)(Math.log10(n)) + 1;
        return helper(n, digits);
    }

    private static int helper(int n, int digits) {
        if (n%10 == n) {
            return n;
        }
        int rem = n % 10;
        return rem * (int)(Math.pow(10, digits-1)) + helper(n/10, digits-1);
    }

}
