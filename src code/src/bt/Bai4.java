package bt;

import java.util.*;

public class Bai4 {

    static int[] parent;

    public static int find(int u) {
        if (parent[u] == u) {
            return u;
        }

        parent[u] = find(parent[u]);

        return parent[u];
    }

    public static void union(int u, int v) {
        int rootU = find(u);
        int rootV = find(v);

        if (rootU != rootV) {
            parent[rootV] = rootU;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();

            parent = new int[n + 1];

            for (int i = 1; i <= n; i++) {
                parent[i] = i;
            }

            for (int i = 0; i < m; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();

                union(u, v);
            }

            int q = sc.nextInt();

            while (q-- > 0) {
                int x = sc.nextInt();
                int y = sc.nextInt();

                if (find(x) == find(y)) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }

        sc.close();
    }
}

