package codeptit.ctdl_001;

import java.util.Scanner;

public class CTDL_001 {
    static int n;
    static int[] a;

    static void backtrack(int i) {
        if (i >= (n + 1) / 2) {
            for(int j = 0; j < n; j++) {
                System.out.print(a[j]);
                if (j < n - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
            return;
        }

        for (int bit = 0; bit <= 1; bit++) {
            a[i] = bit;
            a[n - i - 1] = bit;
            backtrack(i + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        a = new int[n];

        backtrack(0);
    }
}
