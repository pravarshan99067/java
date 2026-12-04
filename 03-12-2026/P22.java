
import java.util.Scanner;

public class P22 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter value of n:");

        int n = sc.nextInt();
        System.out.println("enter value of d:");
        int d = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int j = 0; j < d; j++) {

            int first = a[0];

            for (int i = 0; i < n - 1; i++) {
                a[i] = a[i + 1];
            }

            a[n - 1] = first;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
