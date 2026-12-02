package TH02.BT04;

import java.util.Scanner;

public class BT04 {

    static final long MOD = 1000000007L;
    static long[][] C = new long[110][110];

    static void build() {
        for (int n = 0; n <= 109; n++) {
            C[n][0] = 1;
            C[n][n] = 1;

            for (int k = 1; k < n; k++) {
                C[n][k] = (C[n - 1][k - 1] + C[n - 1][k]) % MOD;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        build();

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();

            System.out.println(C[N + 9][9]);
        }
    }
}
