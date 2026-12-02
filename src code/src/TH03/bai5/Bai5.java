package TH03.bai5;
import java.util.*;

public class Bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];
            int[] res = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            Stack<Integer> st = new Stack<>();

            for (int i = n - 1; i >= 0; i--) {
                while (!st.isEmpty() && st.peek() <= a[i]) {
                    st.pop();
                }

                if (st.isEmpty()) {
                    res[i] = -1;
                } else {
                    res[i] = st.peek();
                }

                st.push(a[i]);
            }

            for (int i = 0; i < n; i++) {
                System.out.print(res[i] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}

