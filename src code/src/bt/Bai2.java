package bt;

import java.util.*;

public class Bai2 {

    public static int BFS(int[][] a, int m, int n) {
        boolean[][] visited = new boolean[m][n];

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{0, 0, 0});
        visited[0][0] = true;

        while (!q.isEmpty()) {
            int[] current = q.poll();

            int i = current[0];
            int j = current[1];
            int steps = current[2];

            if (i == m - 1 && j == n - 1) {
                return steps;
            }

            int k = a[i][j];

            int newRow = i + k;
            int newCol = j + k;

            if (newRow < m && !visited[newRow][j]) {
                visited[newRow][j] = true;
                q.offer(new int[]{newRow, j, steps + 1});
            }

            if (newCol < n && !visited[i][newCol]) {
                visited[i][newCol] = true;
                q.offer(new int[]{i, newCol, steps + 1});
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int m = sc.nextInt();
            int n = sc.nextInt();

            int[][] a = new int[m][n];

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = sc.nextInt();
                }
            }

            System.out.println(BFS(a, m, n));
        }

        sc.close();
    }
}

