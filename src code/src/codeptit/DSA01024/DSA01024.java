package codeptit.DSA01024;

import java.util.Scanner;
import java.util.TreeSet;

public class DSA01024 {
    static int K;
    static String[] names;
    static int[] chosen;

    static void backtrack(int pos, int start) {
        if(pos == K) {
            for(int i = 0; i < K; i++) {
                if(i > 0) {
                    System.out.print(" ");
                }
                System.out.print(names[chosen[i]]);
            }
            System.out.println();
            return;
        }

        for(int i = start; i < names.length - K + pos + 1; i++) {
            chosen[pos] = i;
            backtrack(pos + 1, i + 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        K = scanner.nextInt();

        TreeSet<String> set = new TreeSet<>();
        for(int i = 0; i < N; i++) {
            set.add(scanner.next());
        }

        names = set.toArray(new String[0]);
        chosen = new int[K];

        backtrack(0, 0);
    }
}
