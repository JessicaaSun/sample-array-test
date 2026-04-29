import java.util.Scanner;

public class Problem2 {

    public static int f(int[] a) {
        int sumOdd = 0;
        int sumEven = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 1) {
                sumOdd += a[i];
            } else if (a[i] % 2 == 0) {
                sumEven += a[i];
            }
        }

        return sumOdd - sumEven;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many elements in the array? ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " integers one by one (press Enter after each):");
        for (int i = 0; i < n; i++) {
            System.out.print("  a[" + i + "] = ");
            a[i] = sc.nextInt();
        }
        System.out.println("Result: " + f(a));
        sc.close();
    }
}
