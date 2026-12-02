package TH02.BT06;

import java.util.Scanner;

public class BT06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long[] dp = new long[51];

        dp[1] = 1;
        dp[2] = 2;
        dp[3] = 4;

        for (int i = 4; i <= 50; i++) {
            dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
        }

        int T = sc.nextInt();

        while (T-- > 0) {
            int n = sc.nextInt();
            System.out.println(dp[n]);
        }
    }
}
