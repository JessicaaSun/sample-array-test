import java.util.Scanner;

public class Problem5 {

    public static int[] f(int[] first, int[] second) {
        if (first == null || second == null) return null;

        int count = 0;
        for (int i = 0; i < first.length; i++) {
            for (int j = 0; j < second.length; j++) {
                if (first[i] == second[j]) {
                    count++;
                    break;
                }
            }
        }

        int[] result = new int[count];
        int idx = 0;

        for (int i = 0; i < first.length; i++) {
            for (int j = 0; j < second.length; j++) {
                if (first[i] == second[j]) {
                    result[idx] = first[i];
                    idx++;
                    break;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many elements in the FIRST array? ");
        int n1 = sc.nextInt();
        int[] first = new int[n1];
        System.out.println("Enter " + n1 + " integers for the first array one by one:");
        for (int i = 0; i < n1; i++) {
            System.out.print("  first[" + i + "] = ");
            first[i] = sc.nextInt();
        }

        System.out.print("How many elements in the SECOND array? ");
        int n2 = sc.nextInt();
        int[] second = new int[n2];
        System.out.println("Enter " + n2 + " integers for the second array one by one:");
        for (int i = 0; i < n2; i++) {
            System.out.print("  second[" + i + "] = ");
            second[i] = sc.nextInt();
        }

        int[] result = f(first, second);
        if (result == null) {
            System.out.println("Result: null");
        } else {
            System.out.print("Result: {");
            for (int i = 0; i < result.length; i++) {
                System.out.print(result[i]);
                if (i < result.length - 1) System.out.print(", ");
            }
            System.out.println("}");
        }
        sc.close();
    }
}
