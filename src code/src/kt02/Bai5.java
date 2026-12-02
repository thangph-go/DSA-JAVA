package kt02;

import java.util.Scanner;

public class Bai5 {
    static char[] s;
    static char[] x;
    static boolean[] used;
    static StringBuilder line = new StringBuilder();

    static void generate(int pos) {
        if (pos == s.length) {
            line.append(x).append(' ');
            return;
        }

        for (int i = 0; i < s.length; i++) {
            if (!used[i]) {
                x[pos] = s[i];
                used[i] = true;

                generate(pos + 1);

                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            s = sc.next().toCharArray();

            int n = s.length;
            x = new char[n];
            used = new boolean[n];

            line.setLength(0);
            generate(0);

            if (line.length() > 0) {
                line.setLength(line.length() - 1);
            }

            System.out.println(line);
        }
    }
}
