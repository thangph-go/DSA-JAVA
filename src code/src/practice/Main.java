package practice;


import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static int N;
    static char[] chars;
    static List<String> result;

    static void gen(int pos) {
        if(pos == N) {
            result.add(new String(chars));
            return;
        }

        chars[pos] = 'A';
        gen(pos + 1);
        chars[pos] = 'B';
        gen(pos + 1);
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while(t-- > 0 ){
            N = scanner.nextInt();
            chars = new char[N];
            result = new ArrayList<>();

            result.clear();

            gen(0);
            for(int i = 0; i < result.size(); i++) {
                System.out.print(result.get(i) + " ");
            }
            System.out.println();
        }
    }
}

