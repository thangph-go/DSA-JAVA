package codeptit.DSA01014;

import java.util.Scanner;

public class DSA01014 {
    static int N, K;
    static int S;
    static int count;

    static void backtrack(int start, int selected, int sum) {
        if(sum > S) {
            return;
        }

        if(selected == K) {
            if(sum == S) {
                count++;
            }
            return;
        }

        if(N - start + 1 < K - selected) {
            return;
        }

        for(int i = start; i <= N; i++) {
            backtrack(i + 1, selected + 1, sum + i);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while(true) {
            N = scanner.nextInt();
            K = scanner.nextInt();
            S = scanner.nextInt();
            if(N == 0 && K == 0 && S == 0) {
                break;
            }

            count = 0;
            backtrack(1, 0 ,0);

            System.out.println(count);
        }
    }
}
