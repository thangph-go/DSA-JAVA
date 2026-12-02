package codeptit.DSA02010;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DSA02010 {
    static int N, K;
    static int[] A;
    static List<Integer> current;
    static List<String> result;

    static void backtrack(int start, int total) {
        StringBuilder stringBuilder = new StringBuilder();

        if(total == K) {
            stringBuilder.append("[");
            for(int i = 0; i < current.size(); i++) {
                stringBuilder.append(current.get(i));
                if(i < current.size() - 1) stringBuilder.append(" ");
            }
            stringBuilder.append("]");
            result.add(stringBuilder.toString());
            return;
        }

        for(int j = start; j < N; j++) {
            if(total + A[j] > K) {
                break;
            }

            current.add(A[j]);
            backtrack(j, total + A[j]);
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
            current = new ArrayList<>();
            result = new ArrayList<>();

            backtrack(0, 0);
            if(result.isEmpty()) {
                System.out.println(-1);
            } else {
                System.out.println(String.join("", result));
            }
        }
    }
}
