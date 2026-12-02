package bt;

import java.util.*;

public class Bai3 {

    public static int BFS(String start, String end) {

        int sx = start.charAt(1) - '1';
        int sy = start.charAt(0) - 'a';

        int ex = end.charAt(1) - '1';
        int ey = end.charAt(0) - 'a';

        int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

        int[][] dist = new int[8][8];

        for (int i = 0; i < 8; i++) {
            Arrays.fill(dist[i], -1);
        }

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{sx, sy});
        dist[sx][sy] = 0;

        while (!q.isEmpty()) {

            int[] current = q.poll();

            int x = current[0];
            int y = current[1];

            if (x == ex && y == ey) {
                return dist[x][y];
            }

            for (int i = 0; i < 8; i++) {

                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx >= 0 && nx < 8 &&
                        ny >= 0 && ny < 8 &&
                        dist[nx][ny] == -1) {

                    dist[nx][ny] = dist[x][y] + 1;

                    q.offer(new int[]{nx, ny});
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            String start = sc.next();
            String end = sc.next();

            System.out.println(BFS(start, end));
        }

        sc.close();
    }
}

