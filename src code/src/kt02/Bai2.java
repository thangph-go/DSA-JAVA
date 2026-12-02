package kt02;

import java.util.*;

public class Bai2 {
    static int N, K;
    static int[] A;
    static List<Integer> current;
    static List<String> result;

    static void generate(int pos, int sum) {
        if (sum == K) {
            StringBuilder sb = new StringBuilder();
            sb.append("[");

            for (int i = 0; i < current.size(); i++) {
                if (i > 0) {
                    sb.append(" ");
                }
                sb.append(current.get(i));
            }

            sb.append("]");
            result.add(sb.toString());
            return;
        }

        if (pos == N || sum > K) {
            return;
        }

        current.add(A[pos]);
        generate(pos + 1, sum + A[pos]);

        current.remove(current.size() - 1);
        generate(pos + 1, sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            N = sc.nextInt();
            K = sc.nextInt();

            A = new int[N];

            for (int i = 0; i < N; i++) {
                A[i] = sc.nextInt();
            }

            Arrays.sort(A);

            current = new ArrayList<>();
            result = new ArrayList<>();

            generate(0, 0);

            if (result.isEmpty()) {
                System.out.println("-1");
            } else {
                System.out.println(String.join(" ", result));
            }
        }
    }
}