package practice;

import java.util.Scanner;

public class ToHopKCuaN {
    static int N, K;
    static int[] A;
    static int[] ans;

    static void next() {

        int i = K - 1;
        while(i >= 0 && ans[i] == N - K + i + 1) {
            i--;
        }

        if(i < 0) return;

        ans[i]++;
        for(int j = i + 1; j < N; j++) {
            ans[j] = ans[j - 1] + 1;
        }

        for(int c =  0; c < N; c++) {
            System.out.print(ans[c]);
        }
        System.out.println();

    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            N = scanner.nextInt();
            K = scanner.nextInt();
            A = new int[N];
            for(int i = 0; i < N; i++) {
                A[i] = i + 1;
            }

            ans = new int[K];
            for(int i = 0; i < K; i++) {
                ans[i] = i+1;
            }

            next();
        }
    }
}
