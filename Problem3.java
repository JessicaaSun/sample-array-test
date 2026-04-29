import java.util.Scanner;

public class Problem3 {

    public static char[] f(char[] a, int start, int len) {
        if (a == null) return null;
        if (start < 0 || len < 0) return null;
        if (start >= a.length && len > 0) return null;
        if (start + len > a.length) return null;

        char[] result = new char[len];
        for (int i = 0; i < len; i++) {
            result[i] = a[start + i];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string (will be used as char array, no spaces): ");
        char[] a = sc.next().toCharArray();
        System.out.print("Enter start index (0-based): ");
        int start = sc.nextInt();
        System.out.print("Enter how many characters to extract (length): ");
        int len = sc.nextInt();

        char[] result = f(a, start, len);
        if (result == null) {
            System.out.println("Result: null");
        } else {
            System.out.println("Result: " + new String(result));
        }
        sc.close();
    }
}
