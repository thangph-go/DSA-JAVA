package kt02;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bai1 {
    static int N, K;
    static char[] chars;
    static List<String> result = new ArrayList<>();

    static boolean isValid() {
        int count = 0;

        for(int i = 0; i <= N - K; i++) {
            boolean allA = true;

            for(int j = i; j < i + K; j++) {
                if(chars[j] != 'A') {
                    allA = false;
                    break;
                }
            }

            if(allA) {
                count++;
            }
        }

        if(count == 1) {
            return true;
        } else {
            return false;
        }
    }

    static void generate(int pos) {
        if(pos == N) {
            if(isValid()) {
                result.add(new String(chars));
            }
            return;
        }

        chars[pos] = 'A';
        generate(pos + 1);

        chars[pos] = 'B';
        generate(pos + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        N = scanner.nextInt();
        K = scanner.nextInt();

        chars = new char[N];
        generate(0);
        System.out.println(result.size());
        for(int i = 0; i < result.size(); i++) {
            System.out.println(result.get(i));
        }

    }
}
