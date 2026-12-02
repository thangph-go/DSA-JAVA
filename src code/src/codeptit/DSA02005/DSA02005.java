package codeptit.DSA02005;

import java.util.Scanner;

public class DSA02005 {
    static int len;
    static char[] chars;
    static boolean[] used;
    static char[] ans;

    static void backtrack(int pos) {
        if(pos == len) {
            System.out.print(new String(ans) + " ");
            return;
        }

        for(int i = 0; i < len; i++) {
            if(!used[i]) {
                ans[pos] = chars[i];
                used[i] = true;
                backtrack(pos + 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            String s = scanner.next();
            len = s.length();
            chars = new char[len];
            for(int i = 0; i < len; i++) {
                chars[i] = s.charAt(i);
            }
            used = new boolean[len];
            ans = new char[len];

            backtrack(0);
            System.out.println();
        }
    }
}
