package TH02.BT07;

import java.util.Scanner;

public class BT07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int S = sc.nextInt();

            int[] a = new int[N];

            for (int i = 0; i < N; i++) {
                a[i] = sc.nextInt();
            }

            boolean[] dp = new boolean[S + 1];
            dp[0] = true;

            for (int i = 0; i < N; i++) {
                for (int j = S; j >= a[i]; j--) {
                    if (dp[j - a[i]]) {
                        dp[j] = true;
                    }
                }
            }

            if (dp[S]) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
