package bt;

import java.util.*;

public class Bai8 {

    static int[] parent;

    public static int find(int u) {
        if (parent[u] == u) {
            return u;
        }

        parent[u] = find(parent[u]);

        return parent[u];
    }

    public static boolean union(int u, int v) {
        int rootU = find(u);
        int rootV = find(v);

        if (rootU == rootV) {
            return false;
        }

        parent[rootV] = rootU;

        return true;
    }

    public static int kruskal(int v, int[][] edges) {

        parent = new int[v + 1];

        for (int i = 1; i <= v; i++) {
            parent[i] = i;
        }

        Arrays.sort(edges, (a, b) ->
                Integer.compare(a[2], b[2])
        );

        int sum = 0;
        int count = 0;

        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int x = edges[i][1];
            int w = edges[i][2];

            if (union(u, x)) {
                sum += w;
                count++;
            }

            if (count == v - 1) {
                break;
            }
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int v = sc.nextInt();
            int e = sc.nextInt();

            int[][] edges = new int[e][3];

            for (int i = 0; i < e; i++) {
                edges[i][0] = sc.nextInt();
                edges[i][1] = sc.nextInt();
                edges[i][2] = sc.nextInt();
            }

            System.out.println(kruskal(v, edges));
        }

        sc.close();
    }
}

