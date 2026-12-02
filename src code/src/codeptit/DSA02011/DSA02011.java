package codeptit.DSA02011;

import java.util.Arrays;
import java.util.Scanner;

public class DSA02011 {
    static int N;
    static long S;
    static long[] A;
    static int minCount;

    static void backtrack(int start, long total, int count) {

        if (total == S) {
            minCount = Math.min(minCount, count);
            return;
        }

        if (count >= minCount) {
            return;
        }

        for (int i = start; i < N; i++) {
            if (total + A[i] > S) {
                break;
            }

            backtrack(i + 1, total + A[i], count + 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int T = scanner.nextInt();

        while (T-- > 0) {
            N = scanner.nextInt();
            S = scanner.nextLong();

            A = new long[N];

            for (int i = 0; i < N; i++) {
                A[i] = scanner.nextLong();
            }

            Arrays.sort(A);

            minCount = Integer.MAX_VALUE;

            backtrack(0, 0, 0);

            if (minCount == Integer.MAX_VALUE) {
                System.out.println(-1);
            } else {
                System.out.println(minCount);
            }
        }

    }
}