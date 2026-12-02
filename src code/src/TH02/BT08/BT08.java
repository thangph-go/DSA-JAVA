package TH02.BT08;

import java.util.Scanner;

public class BT08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();

            long[] A = new long[n];
            long[] B = new long[m];
            long[] C = new long[k];

            for (int i = 0; i < n; i++) {
                A[i] = sc.nextLong();
            }

            for (int i = 0; i < m; i++) {
                B[i] = sc.nextLong();
            }

            for (int i = 0; i < k; i++) {
                C[i] = sc.nextLong();
            }

            int i = 0, j = 0, t = 0;

            boolean found = false;

            StringBuilder sb = new StringBuilder();

            while (i < n && j < m && t < k) {

                if (A[i] == B[j] && B[j] == C[t]) {
                    sb.append(A[i]).append(" ");
                    found = true;

                    i++;
                    j++;
                    t++;
                }
                else {
                    long min = Math.min(A[i],
                            Math.min(B[j], C[t]));

                    if (A[i] == min) i++;
                    else if (B[j] == min) j++;
                    else t++;
                }
            }

            if (found) {
                System.out.println(sb.toString().trim());
            } else {
                System.out.println("NO");
            }
        }
    }
}
