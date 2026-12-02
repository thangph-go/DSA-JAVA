package binarytree;

import java.util.*;
import java.io.*;

public class Bai3 {

    static int bfs(ArrayList<Integer>[] adj, int N) {
        int[] dist = new int[N + 1];
        Arrays.fill(dist, -1);

        int[] queue = new int[N];
        int front = 0;
        int rear = 0;

        queue[rear++] = 1;
        dist[1] = 0;

        int maxHeight = 0;

        while (front < rear) {
            int u = queue[front++];

            for (int v : adj[u]) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;

                    maxHeight = Math.max(maxHeight, dist[v]);

                    queue[rear++] = v;
                }
            }
        }

        return maxHeight;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int T = Integer.parseInt(br.readLine().trim());

        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine().trim());

            ArrayList<Integer>[] adj = new ArrayList[N + 1];

            for (int i = 1; i <= N; i++) {
                adj[i] = new ArrayList<>();
            }

            for (int i = 0; i < N - 1; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());

                int u = Integer.parseInt(st.nextToken());
                int v = Integer.parseInt(st.nextToken());

                adj[u].add(v);
                adj[v].add(u);
            }

            System.out.println(bfs(adj, N));
        }
    }
}

