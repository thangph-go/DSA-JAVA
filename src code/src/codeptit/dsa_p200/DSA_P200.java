package codeptit.dsa_p200;

import java.io.*;
import java.util.*;

public class DSA_P200 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        StringBuilder sb = new StringBuilder();

        st.nextToken();
        int T = (int) st.nval; // số bộ test

        for (int t = 0; t < T; t++) {
            st.nextToken();
            int n = (int) st.nval;

            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                st.nextToken();
                a[i] = (int) st.nval;
            }

            Arrays.sort(a); // sắp xếp tăng dần

            for (int i = 0; i < n; i++) {
                sb.append(a[i]);
                if (i != n - 1) sb.append(' ');
            }
            sb.append('\n');
        }

        System.out.print(sb);
    }
}