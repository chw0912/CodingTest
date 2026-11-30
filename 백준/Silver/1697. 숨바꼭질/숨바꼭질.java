// [Silver 1] 1697. 숨바꼭질

import java.io.*;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.StringTokenizer;

import static java.lang.System.in;
import static java.lang.System.out;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(out));
    static StringTokenizer st;
    static final int MAX_SIZE = 100_000;

    static int N, K; // N: 수빈이의 위치, K: 동생의 위치
    static LinkedList<Integer> queue = new LinkedList<>();
    static int[] result; // 해당 위치까지의 최소 이동 시간을 기록
    static int ans; // 정답

    public static void main(String[] args) throws IOException {
        input();
        solve();
        output();
    }

    static void input() throws IOException {
        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        result = new int[100_001];
        Arrays.fill(result, Integer.MAX_VALUE);
    }

    static void solve() {

        // 동생의 위치가 수빈이의 위치보다 작은 곳에 위치할 경우
        if (N >= K) {
            result[K] = N - K;
            return;
        }

        // 동생의 위치가 수빈이의 위치보다 큰 곳에 위치할 경우
        queue.offer(N);
        result[N] = 0;

        while (!queue.isEmpty()) {
            int cur = queue.poll();

            if (cur == K) return;

            int[] moves = {cur + 1, cur - 1, cur * 2};

            for (int next : moves) {
                // 범위를 벗어난 경우
                if (next > MAX_SIZE || next < 0) continue;

                if (result[next] > result[cur] + 1) {
                    result[next] = result[cur] + 1;
                    queue.offer(next);
                }

            }
        }


    }

    static void output() throws IOException {
        bw.write(result[K] + "\n");
        bw.flush();
    }
}

