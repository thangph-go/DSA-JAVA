package codeptit.DSA02012;

import java.util.Scanner;

public class DSA02012 {
    static int N, M;
    static int[][] matrix;
    static int cnt;

    static void count(int x, int y) {
        if(x == M - 1 && y == N - 1) {
            cnt++;
            return;
        }

        if(x < M - 1) {
            count(x + 1, y);
        }
        if(y < N - 1) {
            count(x, y + 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            M = scanner.nextInt();
            N = scanner.nextInt();
            matrix = new int[M][N];
            for(int i = 0; i < M; i++) {
                for(int  j = 0; j < N; j++) {
                    matrix[i][j] = scanner.nextInt();
                }
            }
            cnt = 0;
            count(0, 0);

            System.out.println(cnt);




        }
    }
}
