package Arrays;
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x2 = new int[n];
        for (int i = 0; i < n; i++) {
            x2[i] = sc.nextInt();
        }
        reverse(x2, n);
    }

    public static void reverse(int[] arr, int n) {
        int i = 0, j = n - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        for (i = 0; i < n; i++) {
            System.out.print(" " + arr[i]);
        }
    }
}
