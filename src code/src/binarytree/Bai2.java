package binarytree;

import java.util.*;
import java.io.*;

public class Bai2 {

    static StringBuilder sb;

    static void postOrder(int[] a, int left, int right) {
        if (left > right) {
            return;
        }

        int mid = (left + right) / 2;

        postOrder(a, left, mid - 1);
        postOrder(a, mid + 1, right);

        sb.append(a[mid]).append(" ");
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int T = Integer.parseInt(br.readLine().trim());

        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine().trim());

            int[] a = new int[N];

            int index = 0;

            while (index < N) {
                StringTokenizer st = new StringTokenizer(br.readLine());

                while (st.hasMoreTokens() && index < N) {
                    a[index++] = Integer.parseInt(st.nextToken());
                }
            }

            Arrays.sort(a);

            sb = new StringBuilder();

            postOrder(a, 0, N - 1);

            if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }

            System.out.println(sb);
        }
    }
}

