package quay_lui;

import java.util.Scanner;

public class NextPermutation {
    static int N;
    static char[] chars;
    static boolean[] used;

    static void backtrack(int i) {
        if(i == N) {
            System.out.println(new String(chars));
            return;
        }

        for(int j = 1; j <= N; j++) {
            if(!used[j]) {
                chars[i] = (char) (j + '0');
                used[j] = true;

                backtrack(i + 1);
                used[j] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        N = scanner.nextInt();
        chars = new char[N];
        used = new boolean[N + 1];

        backtrack(0);
    }

}
