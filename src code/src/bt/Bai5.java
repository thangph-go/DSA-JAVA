package bt;

import java.util.*;

public class Bai5 {
    static int n, m, k;
    static boolean[][] adj;
    static int[] color;

    static boolean isSafe(int u, int c) {
        for (int v = 1; v <= n; v++) {
            if (adj[u][v] && color[v] == c) {
                return false;
            }
        }
        return true;
    }

    static boolean backtrack(int u) {
        if (u > n) {
            return true;
        }

        for (int c = 1; c <= k; c++) {
            if (isSafe(u, c)) {
                color[u] = c;

                if (backtrack(u + 1)) {
                    return true;
                }

                color[u] = 0;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            n = sc.nextInt();
            m = sc.nextInt();
            k = sc.nextInt();

            adj = new boolean[n + 1][n + 1];
            color = new int[n + 1];

            for (int i = 0; i < m; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();

                adj[u][v] = true;
                adj[v][u] = true;
            }

            System.out.println(backtrack(1) ? "YES" : "NO");
        }

        sc.close();
    }
}

