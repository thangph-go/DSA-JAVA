package TH02.BT10;

import java.util.Scanner;

public class BT10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int Q = sc.nextInt();

        long[] prefix = new long[N + 1];

        for (int i = 1; i <= N; i++) {
            int x = sc.nextInt();

            prefix[i] = prefix[i - 1] + Math.max(0, x);
        }

        while (Q-- > 0) {
            int L = sc.nextInt();
            int R = sc.nextInt();

            long ans = prefix[R] - prefix[L - 1];

            System.out.println(ans);
        }
    }
}
