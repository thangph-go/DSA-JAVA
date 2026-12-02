package codeptit.dsa_p011;

import java.util.*;

public class DSA_P011 {
    static int n, m;
    static char[][] grid;
    static boolean[][] visited;

    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    static void bfs(int sx, int sy) {
        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{sx, sy});
        visited[sx][sy] = true;

        while(!queue.isEmpty()) {
            int[] current = queue.poll();

            int x = current[0];
            int y = current[1];

            for(int k = 0; k < 4; k++) {
                int nx = x + dx[k];
                int ny = y + dy[k];

                if(nx < 0 || nx > n || ny < 0 || ny > m) {
                    continue;
                }

                if(visited[nx][ny]) {
                    continue;
                }

                if(grid[nx][ny] != '#') {
                    continue;
                }

                visited[nx][ny] = true;
                queue.offer(new int[]{nx, ny});
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        m = scanner.nextInt();

        grid = new char[n][m];
        visited = new boolean[n][m];

        for(int i = 0; i < n; i++) {
            String s = scanner.next();
            grid[i] = s.toCharArray();
        }

        int count = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == '#' && !visited[i][j]) {
                    count++;
                    bfs(i, j);
                }
            }
        }
        System.out.println(count);
    }
}
