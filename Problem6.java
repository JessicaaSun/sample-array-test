import java.util.Scanner;

public class Problem6 {

    public static int f(int[] a) {
        for (int i = 0; i < a.length; i++) {
            int leftSum = 0;
            int rightSum = 0;

            for (int j = 0; j < i; j++) {
                leftSum += a[j];
            }
            for (int k = i + 1; k < a.length; k++) {
                rightSum += a[k];
            }

            if (leftSum == rightSum) {
                return i;
            }
        }

        return -1;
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
