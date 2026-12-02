package bt;

import java.io.*;

public class Bai6 {
    static int[] parent;
    static int[] size;
    static long[] edgeCount;

    static int find(int u) {
        if (parent[u] != u) {
            parent[u] = find(parent[u]);
        }
        return parent[u];
    }

    static void union(int u, int v) {
        int rootU = find(u);
        int rootV = find(v);

        if (rootU == rootV) return;

        if (size[rootU] < size[rootV]) {
            int temp = rootU;
            rootU = rootV;
            rootV = temp;
        }

        parent[rootV] = rootU;
        size[rootU] += size[rootV];
    }

    public static void main(String[] args) throws IOException {
        FastScanner sc = new FastScanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            parent = new int[n + 1];
            size = new int[n + 1];
            edgeCount = new long[n + 1];

            int[] u = new int[m];
            int[] v = new int[m];

            for (int i = 1; i <= n; i++) {
                parent[i] = i;
                size[i] = 1;
            }

            for (int i = 0; i < m; i++) {
                u[i] = sc.nextInt();
                v[i] = sc.nextInt();

                union(u[i], v[i]);
            }

            for (int i = 0; i < m; i++) {
                int root = find(u[i]);
                edgeCount[root]++;
            }

            boolean perfect = true;

            for (int i = 1; i <= n; i++) {
                if (parent[i] == i) {
                    long k = size[i];
                    long expected = k * (k - 1) / 2;

                    if (edgeCount[i] != expected) {
                        perfect = false;
                        break;
                    }
                }
            }

            System.out.println(perfect ? "YES" : "NO");
        }
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;

                if (len <= 0) return -1;
            }

            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c;

            do {
                c = read();
            } while (c <= ' ' && c != -1);

            int sign = 1;

            if (c == '-') {
                sign = -1;
                c = read();
            }

            int num = 0;

            while (c > ' ') {
                num = num * 10 + c - '0';
                c = read();
            }

            return num * sign;
        }
    }
}
