import java.util.Scanner;

public class Problem4 {

    public static int f(int n) {
        boolean negative = false;
        if (n < 0) {
            negative = true;
            n = n * -1;
        }

        int reversed = 0;
        while (n != 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n = n / 10;
        }

        if (negative == true) {
            return reversed * -1;
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer to reverse (can be negative): ");
        int n = sc.nextInt();
        System.out.println("Result: " + f(n));
        sc.close();
    }
}
