package Arrays;

import java.util.Scanner;

public class RotateArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] k = new int[n];
        for (int i = 0; i < n; i++) {
            k[i] = sc.nextInt();
        }
        int d = sc.nextInt();

        int[] m = new int[n];
        rotate(k, m, n, d);
    }

    public static void rotate(int[] arr, int[] x2, int n, int d) {
        d = d % n; // normalize rotation
        int index = 0;

        for (int i = d; i < n; i++) {
            x2[index++] = arr[i];
        }
        for (int i = 0; i < d; i++) {
            x2[index++] = arr[i];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(x2[i] + " ");
        }
    }
}
