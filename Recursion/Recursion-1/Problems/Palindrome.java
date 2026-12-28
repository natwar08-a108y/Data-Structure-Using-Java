import java.util.Scanner;

public class Palindrome {
    static int sum = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(); // Or use int n = 505;

        int reversed = pali(n);

        if (n == reversed) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }

        sc.close();
    }

    static int pali(int n) {
        if (n == 0) {
            return sum;
        }
        int rem = n % 10;
        sum = sum * 10 + rem;
        return pali(n / 10); // Added 'return' here
    }
}
