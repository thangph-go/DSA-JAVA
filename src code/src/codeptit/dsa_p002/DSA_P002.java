package codeptit.dsa_p002;

import java.util.Scanner;

public class DSA_P002 {
    static int n;
    static  int[] a;
    static boolean[] used;
    static int count = 1;

    static void backtrack(int pos) {
        if (pos == n) {
            System.out.print(count++ + ": ");
            for (int i = 0; i < n; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
            return;
        }

        for(int i = 1; i <= n; i++) {
            if(!used[i]) {
                a[pos] = i;
                used[i] = true;

                backtrack(pos + 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        n = scanner.nextInt();
        a = new int[n];
        used = new boolean[n + 1];

        backtrack(0);
    }
}
