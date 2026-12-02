package codeptit.DSA01007;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA01007 {
    static int N;
    static char[] chars;
    static List<String> result;

    static void generate(int pos) {
        if(pos == N) {
            result.add(new String(chars));
            return;
        }

        chars[pos] = 'A';
        generate(pos + 1);

        chars[pos] = 'B';
        generate(pos + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T > 0) {
            N = scanner.nextInt();
            chars = new char[N];
            result = new ArrayList<>();
            result.clear();

            generate(0);
            for(int i = 0; i < result.size(); i++) {
                System.out.print(result.get(i) + " ");
            }
            System.out.println();
            T--;
        }
    }
}
