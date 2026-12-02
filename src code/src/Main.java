
import java.util.*;

public class Main {
    static int N;
    static int[][] A;
    static List<String> result;

    static void backtrack(int row, int col, String path) {
        // Neu da den dich
        if (row == N - 1 && col == N - 1) {
            result.add(path);
            return;
        }

        // Thu di xuong (D)
        if (row + 1 < N && A[row + 1][col] == 1) {
            backtrack(row + 1, col, path + "D");
        }

        // Thu sang phai (R)
        if (col + 1 < N && A[row][col + 1] == 1) {
            backtrack(row, col + 1, path + "R");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            N = sc.nextInt();
            A = new int[N][N];

            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    A[i][j] = sc.nextInt();
                }
            }

            result = new ArrayList<>();

            // Kiem tra o bat dau va o dich
            if (A[0][0] == 1 && A[N - 1][N - 1] == 1) {
                backtrack(0, 0, "");
            }

            if (result.isEmpty()) {
                System.out.println(-1);
            } else {
                System.out.println(String.join(" ", result));
            }
        }

        sc.close();
    }
}