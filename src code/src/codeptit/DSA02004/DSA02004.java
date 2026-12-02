package codeptit.DSA02004;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA02004 {
    static int N;
    static int[][] matrix;
    static List<String> result;
    static boolean[][] visited;

    static void backtrack(int row, int col, String path) {
        if(row == N - 1 && col == N - 1) {
            result.add(path);
            return;
        }

        if(row < N - 1 && matrix[row + 1][col] == 1) {
            if(!visited[row + 1][col]) {
                visited[row+1][col] = true;
                backtrack(row + 1, col, path + 'D');
                visited[row+1][col] = false;
            }
        }

        if(col > 0 && matrix[row][col - 1] == 1) {
            if(!visited[row][col - 1]) {
                visited[row][col-1] = true;
                backtrack(row, col - 1, path + 'L');
                visited[row][col-1] = false;
            }
        }

        if(col < N - 1 && matrix[row][col + 1] == 1) {
            if(!visited[row][col + 1]) {
                visited[row][col+1] = true;
                backtrack(row, col + 1, path + 'R');
                visited[row][col+1] = false;
            }
        }

        if(row > 0 && matrix[row - 1][col] == 1) {
            if(!visited[row - 1][col]) {
                visited[row-1][col] = true;
                backtrack(row - 1, col, path + 'U');
                visited[row-1][col] = false;
            }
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

            result = new ArrayList<>();
            visited = new boolean[N][N];

            if(matrix[0][0] == 1 && matrix[N - 1][N - 1] == 1) {
                visited[0][0] = true;
                backtrack(0, 0, "");
            }

            if(result.isEmpty()) {
                System.out.println(-1);
            } else {
                for(String re: result) {
                    System.out.print(re + " ");
                }
                System.out.println();
            }
        }
    }
}
