package codeptit.DSA02006;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DSA02006 {
    static int N, K;
    static int[] A;
    static List<Integer> current;
    static List<String> result;

    static void backtrack(int start, int sum) {
        if(sum == K) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[");
            for(int i = 0; i < current.size(); i++) {
                if(i > 0) {
                    stringBuilder.append(" ");
                }
                stringBuilder.append(current.get(i));
            }
            stringBuilder.append("]");
            result.add(new String(stringBuilder));
            return;
        }

        if(sum > K) {
            return;
        }

        for(int i = start; i < N; i++) {
            current.add(A[i]);
            backtrack(i + 1, sum + A[i]);
            current.remove(current.size() - 1);
        }
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            N = scanner.nextInt();
            K = scanner.nextInt();
            A = new int[N];
            for(int i = 0; i < N; i++) {
                A[i] = scanner.nextInt();
            }

            Arrays.sort(A);
            result = new ArrayList<>();
            current = new ArrayList<>();

            backtrack(0, 0);
            if(result.isEmpty()) {
                System.out.println(-1);
            } else {
                for(String s: result) {
                    System.out.print(s + " ");
                }
                System.out.println();
            }
        }
    }
}
