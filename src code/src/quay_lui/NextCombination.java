package quay_lui;

import java.util.Scanner;

public class NextCombination {
    static int N, K;
    static char[] chars;

    static void next(int i, int start) {
        if(i == K) {
            System.out.println(new String(chars));
            return;
        }

        for(int j = start; j <= N - K + i + 1; j++) {
            chars[i] = (char) (j + '0');
            next(i + 1, j + 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        N = scanner.nextInt();
        K = scanner.nextInt();
        chars = new char[K];

        next(0, 1);
    }
}
