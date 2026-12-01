// [Silver 1] 10844. 쉬운 계단 수

import java.io.*;
import java.util.StringTokenizer;

import static java.lang.System.in;
import static java.lang.System.out;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(out));
    static StringTokenizer st;

    static final int MOD = 1_000_000_000;

    static int N;
    static int[][] dp;
    static int ans;

    public static void main(String[] args) throws IOException {
        input();
        solve();
        output();
    }

    static void input() throws IOException {
        N = Integer.parseInt(br.readLine());

        dp = new int[N+1][10];

        for (int i = 1; i <= 9; i++) {
            dp[1][i] = 1;
        }
    }

    static void solve() {
        for (int len = 2; len <= N; len++) {
            dp[len][0] = dp[len-1][1] % MOD;
            for (int digit = 1; digit <= 8; digit++) {
                dp[len][digit] = (dp[len - 1][digit - 1] + dp[len - 1][digit + 1]) % MOD;
            }
            dp[len][9]  = dp[len-1][8] % MOD;
        }

        for (int digit = 0; digit <= 9; digit++) {
            ans = (ans + dp[N][digit]) % MOD;
        }
    }

    static void output() throws IOException {
        bw.write(ans + "\n");
        bw.flush();
    }
}

