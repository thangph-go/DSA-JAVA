package practice;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Try {
    static int N, K;
    static char[] chars;
    static List<String> result;

    static boolean isValid(char[] chars) {
        int check = 0;
        for(int i = 0; i <= N - K; i++) {
            boolean kA = true;
            for(int j = i; j < i + K; j++) {
                if(chars[j] != 'A') {
                    kA = false;
                    break;
                }
            }
            if(kA) check++;
        }

        if(check == 1) return true;
        else return false;
    }

    static void generate(int pos) {
        if(pos == N) {
            if(isValid(chars)) {
                result.add(new String(chars));
                return;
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
        result = new ArrayList<>();

        result.clear();
        generate(0);

        System.out.println(result.size());
        for(int i = 0; i < result.size(); i++) {
            System.out.println(result.get(i));
        }

    }

}
