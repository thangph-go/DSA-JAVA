package codeptit.DSA02009;

import java.util.Arrays;
import java.util.Scanner;

public class DSA02009 {
    static int N, K, target;
    static int[] A;
    static int[] sum;

    static boolean backtrack(int index) {
        if(index == N) {
            return true;
        }

        for(int j = 0; j < K; j++) {
            if(j > 0 && sum[j] == sum[j-1]) {
                continue;
            }

            if(sum[j] + A[index] > target) {
                continue;
            }

            sum[j] += A[index];
            if(backtrack(index + 1)) {
                return true;
            }
            sum[j] -=  A[index];

            if(sum[j] == 0) {
                break;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            N = scanner.nextInt();
            K =scanner.nextInt();
            A = new int[N];
            int total = 0;
            for(int i=0; i< N; i++) {
                A[i] = scanner.nextInt();
                total += A[i];
            }

            target = total / K;

            if(N < K || total % K != 0) {
                System.out.println(0);
                continue;
            }

            if(total == 0) {
                System.out.println(1);
                continue;
            }

            Arrays.sort(A);
            for(int i =0; i < N / 2; i++) {
                int temp = A[i];
                A[i] = A[N-1-i];
                A[N-1-i] = temp;
            }

            sum = new int[K];
            System.out.println(backtrack(0) ? 1: 0);
        }
    }
}
