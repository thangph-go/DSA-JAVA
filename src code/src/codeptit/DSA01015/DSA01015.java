package codeptit.DSA01015;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class DSA01015 {
    static String solve(int N) {
        Queue<String> queue = new LinkedList<>();

        queue.offer("9");
        while(!queue.isEmpty()) {
            String x = queue.poll();

            int remainder = 0;
            for(int i = 0; i < x.length(); i++) {
                remainder = (remainder * 10 + (x.charAt(i) - '0')) % N;
            }

            if(remainder == 0) {
                return x;
            }

            queue.offer(x + "0");
            queue.offer(x + "9");

        }
        return "";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T > 0) {
            int N = scanner.nextInt();
            System.out.println(solve(N));

            T--;
        }
    }
}
