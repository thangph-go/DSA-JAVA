package binarytree;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Bai4 {
    static final long MOD = 1000000007L;
    static final long BASE = 31L;

    static long[] powBase;
    static long[] hashForward;
    static long[] hashReverse;
    static int n;

    static void preparePow(int maxN) {
        powBase = new long[maxN + 1];
        powBase[0] = 1;
        for (int i = 1; i <= maxN; i++) {
            powBase[i] = (powBase[i - 1] * BASE) % MOD;
        }
    }

    static long[] treeF;
    static long[] treeR;

    static void build(int node, int start, int end, String s) {
        if (start == end) {
            long val = s.charAt(start - 1) - '0' + 1;
            treeF[node] = val;
            treeR[node] = val;
            return;
        }
        int mid = (start + end) / 2;
        build(2 * node, start, mid, s);
        build(2 * node + 1, mid + 1, end, s);

        int lenRight = end - mid;
        treeF[node] = (treeF[2 * node] * powBase[lenRight] + treeF[2 * node + 1]) % MOD;
        treeR[node] = (treeR[2 * node + 1] * powBase[mid - start + 1] + treeR[2 * node]) % MOD;
    }

    static void update(int node, int start, int end, int idx, long val) {
        if (start == end) {
            treeF[node] = val;
            treeR[node] = val;
            return;
        }
        int mid = (start + end) / 2;
        if (idx <= mid) {
            update(2 * node, start, mid, idx, val);
        } else {
            update(2 * node + 1, mid + 1, end, idx, val);
        }
        int lenRight = end - mid;
        treeF[node] = (treeF[2 * node] * powBase[lenRight] + treeF[2 * node + 1]) % MOD;
        treeR[node] = (treeR[2 * node + 1] * powBase[mid - start + 1] + treeR[2 * node]) % MOD;
    }

    static class Result {
        long f, r;
        int len;
        Result(long f, long r, int len) {
            this.f = f;
            this.r = r;
            this.len = len;
        }
    }

    static Result query(int node, int start, int end, int l, int r) {
        if (r < start || end < l) {
            return new Result(0, 0, 0);
        }
        if (l <= start && end <= r) {
            return new Result(treeF[node], treeR[node], end - start + 1);
        }
        int mid = (start + end) / 2;
        Result leftRes = query(2 * node, start, mid, l, r);
        Result rightRes = query(2 * node + 1, mid + 1, end, l, r);

        if (leftRes.len == 0) return rightRes;
        if (rightRes.len == 0) return leftRes;

        long newF = (leftRes.f * powBase[rightRes.len] + rightRes.f) % MOD;
        long newR = (rightRes.r * powBase[leftRes.len] + leftRes.r) % MOD;
        int newLen = leftRes.len + rightRes.len;

        return new Result(newF, newR, newLen);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine().trim();
        n = s.length();

        preparePow(n);

        treeF = new long[4 * n];
        treeR = new long[4 * n];

        build(1, 1, n, s);

        int q = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < q; i++) {
            String line = br.readLine().trim();
            StringTokenizer st = new StringTokenizer(line);
            char type = st.nextToken().charAt(0);

            if (type == 'q') {
                int l = Integer.parseInt(st.nextToken());
                int r = Integer.parseInt(st.nextToken());
                Result res = query(1, 1, n, l, r);
                if (res.f == res.r) {
                    sb.append("YES\n");
                } else {
                    sb.append("NO\n");
                }
            } else if (type == 'c') {
                int idx = Integer.parseInt(st.nextToken());
                long val = st.nextToken().charAt(0) - '0' + 1;
                update(1, 1, n, idx, val);
            }
        }
        System.out.print(sb);
    }
}
