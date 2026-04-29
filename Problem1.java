import java.util.Scanner;

public class Problem1 {

    public static int f(int[] a) {
        if (a.length == 0 || a.length % 2 == 0) return 0;

        int mid = a.length / 2;
        int midVal = a[mid];

        for (int i = 0; i < a.length; i = i + 1) {
            if (i == mid) continue;
            if (a[i] <= midVal) {
                return 0;
            }
        }
        return 1;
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
