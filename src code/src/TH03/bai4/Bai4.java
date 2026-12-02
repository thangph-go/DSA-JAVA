package TH03.bai4;

import java.util.*;

public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            Stack<Long> st = new Stack<>();

            for (int i = 0; i < n; i++) {
                String s = sc.next();

                if (s.equals("+") || s.equals("-") ||
                        s.equals("*") || s.equals("/")) {

                    long b = st.pop();
                    long a = st.pop();

                    long res = 0;

                    switch (s) {
                        case "+":
                            res = a + b;
                            break;
                        case "-":
                            res = a - b;
                            break;
                        case "*":
                            res = a * b;
                            break;
                        case "/":
                            res = a / b;
                            break;
                    }

                    st.push(res);
                } else {
                    st.push(Long.parseLong(s));
                }
            }

            System.out.println(st.pop());
        }

        sc.close();
    }
}

