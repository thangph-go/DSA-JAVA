package codeptit.DSA02013;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA02013 {
    static int N, P, S;
    static List<Integer> primes;
    static int[] sum;
    static List<String> result;

    static boolean isPrime(int num) {
        if(num < 2) return false;
        if(num == 2) return true;
        for(int i = 2; i < Math.sqrt(num) + 1; i++) {
            if(num % i == 0) return false;
        }
        return true;
    }

    static void backtrack(int index, int start, int total) {
        if(total > S) return;

        if(index == N) {
            if(total == S) {
                StringBuilder stringBuilder = new StringBuilder();
                for(int i = 0; i < sum.length; i++) {
                    stringBuilder.append(sum[i]);
                    if(i < sum.length - 1) {
                        stringBuilder.append(" ");
                    }
                }
                result.add(new String(stringBuilder));
            }
            return;
        }

        for(int i = start; i < primes.size(); i++) {
            if(total + primes.get(i) > S) return;
            sum[index] = primes.get(i);
            backtrack(index + 1, i + 1, total + primes.get(i));

        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            N = scanner.nextInt();
            P = scanner.nextInt();
            S = scanner.nextInt();
            sum = new int[N];
            primes = new ArrayList<>();
            result = new ArrayList<>();

//            primes.clear();
//            result.clear();

            for(int i = P + 1; i <= S; i++) {
                if(isPrime(i)) {
                    primes.add(i);
                }
            }

            backtrack(0, 0, 0);
            System.out.println(result.size());
            for(String s: result) {
                System.out.println(s);
            }

        }
    }
}
