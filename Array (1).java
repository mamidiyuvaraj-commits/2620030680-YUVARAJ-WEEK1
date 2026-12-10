import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] a = new int[N];

        for (int i = 0; i < N; i++) {
            a[i] = sc.nextInt();
        }

        int M = sc.nextInt();
        int[] b = new int[M];

        for (int i = 0; i < M; i++) {
            b[i] = sc.nextInt();
        }

        int[] c = new int[N + M];

        for (int i = 0; i < N; i++) {
            c[i] = a[i];
        }

        for (int i = 0; i < M; i++) {
            c[N + i] = b[i];
        }

        for (int i = 0; i < N + M; i++) {
            System.out.print(c[i] + " ");
        }
    }
}