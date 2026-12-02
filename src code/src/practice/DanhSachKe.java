package practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DanhSachKe {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bufferedReader.readLine().trim());
        int[][] a = new int[n+1][n+1];

        for(int i = 1; i <= n; i++) {
            String line = bufferedReader.readLine();

            if(line==null || line.trim().isEmpty()) {
                continue;
            }

            String[] neighbors = line.trim().split("\\s+");

            for(String s: neighbors) {
                int j = Integer.parseInt(s);
                a[i][j] = 1;
            }
        }

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                System.out.print(a[i][j]);
                if(j < n) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
