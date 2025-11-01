package Arrays;
import java.util.Scanner;

public class Segregate0_sAnd1_S {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
        }

        int numberOfZeros = 0;
        for (int i = 0; i < n; i++) {
            if (x[i] == 0) {
                numberOfZeros++;
            }
        }

        for (int i = 0; i < numberOfZeros; i++) {
            x[i] = 0;
        }
        for (int i = numberOfZeros; i < n; i++) {
            x[i] = 1;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(x[i] + " ");
        }
    }
}
