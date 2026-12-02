package codeptit.DSA01008;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA01008 {
    static int N, K;
    static char[] chars;
    static List<String> result = new ArrayList<>();

    static boolean isValid(char[] chars) {
        int count = 0;
        for(int i = 0; i < N; i++) {
            if(chars[i] == '1') {
                count++;
            }
        }
        if (count == K) {
            return true;
        }
        return false;
    }

    static void generate(int pos) {
        if(pos == N) {
            if(isValid(chars)) {
                result.add(new String(chars));
            }
            return;
        }

        chars[pos] = '0';
        generate(pos + 1);
        chars[pos] = '1';
        generate(pos + 1);
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T>0) {
            N = scanner.nextInt();
            K = scanner.nextInt();
            chars = new char[N];
            result.clear();
            generate(0);
            for(int i = 0; i < result.size(); i++) {
                System.out.println(result.get(i));
            }
            T--;
        }
    }
}
