package codeptit.DSA02007;

import java.util.Scanner;

public class DSA02007 {
    static char[] chars;
    static String max;

    static void swap(int pos, int i) {
        char temp = chars[pos];
        chars[pos] = chars[i];
        chars[i] = temp;
    }

    static void backtrack(int pos, int K) {
        String current = new String(chars);
        if(current.compareTo(max) > 0) {
            max = current;
        }

        if(pos == chars.length || K == 0) {
            return;
        }

        char biggest = chars[pos];
        for(int i = pos + 1; i < chars.length; i++) {
            if(biggest < chars[i]) {
                biggest = chars[i];
            }
        }

        if(chars[pos] == biggest) {
            backtrack(pos + 1, K);
            return;
        }

        for(int i = chars.length - 1; i > pos; i--) {
            if(chars[i] == biggest) {
                swap(pos, i);
                backtrack(pos + 1, K-1);
                swap( pos, i);
            }
        }
    }




    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            int K = scanner.nextInt();
            chars = scanner.next().toCharArray();
            max = new String(chars);

            backtrack(0, K);
            System.out.println(max);

        }
    }
}
