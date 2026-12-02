package kt02;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int K = sc.nextInt();

        int[] a = new int[N];

        for (int i = 0; i < N; i++) {
            a[i] = sc.nextInt();
        }

        BigInteger[][] dp = new BigInteger[N][K + 1];

        for (int i = 0; i < N; i++) {
            Arrays.fill(dp[i], BigInteger.ZERO);
            dp[i][1] = BigInteger.ONE;
        }

        for (int j = 2; j <= K; j++) {
            for (int i = 0; i < N; i++) {
                for (int t = 0; t < i; t++) {
                    if (a[t] < a[i]) {
                        dp[i][j] = dp[i][j].add(dp[t][j - 1]);
                    }
                }
            }
        }

        BigInteger answer = BigInteger.ZERO;

        for (int i = 0; i < N; i++) {
            answer = answer.add(dp[i][K]);
        }

        System.out.println(answer);

    }
}
