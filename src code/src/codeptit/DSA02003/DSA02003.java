package codeptit.DSA02003;

import java.util.Scanner;

public class DSA02003 {
    static int N;
    static int[][] matrix;
    static char[] ways;
    static boolean found;

    static void escape(int row, int col, int pos) {
        if(row == N - 1 && col == N - 1) {
            if (found) {
                System.out.print(" ");
            }
            System.out.print(new String(ways, 0, pos));
            found = true;
            return;
        }

        if(row < N - 1 && matrix[row + 1][col] == 1) {
            ways[pos] = 'D';
            escape(row + 1, col, pos + 1);
        }

        if(col < N - 1 && matrix[row][col + 1] == 1) {
            ways[pos] = 'R';
            escape(row, col + 1, pos + 1);
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            N = scanner.nextInt();
            matrix = new int[N][N];
            for(int i = 0; i < N; i++) {
                for(int j = 0; j < N; j++) {
                    matrix[i][j] = scanner.nextInt();
                }
            }
            ways = new char[2 * N];
            found = false;

            if(matrix[0][0] != 0) {
                escape(0, 0, 0);
            }

            if(!found) {
                System.out.println(-1);
            }
            System.out.println();
        }
    }
}
