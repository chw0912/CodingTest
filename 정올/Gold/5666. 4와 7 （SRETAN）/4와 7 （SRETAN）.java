// [Gold 4] 5666. 4와 7(SRETAN)

import java.io.*;
import java.util.StringTokenizer;

import static java.lang.System.in;
import static java.lang.System.out;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(out));
    static StringTokenizer st;
    static int K;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        input();
        solve();
        output();
    }

    static void input() throws IOException {
        K = Integer.parseInt(br.readLine().trim());
        
    }

    static void solve() {
        String binary = Integer.toBinaryString(K+1);

        for (int i = 1; i < binary.length(); i++) {
            if (binary.charAt(i) == '0') sb.append('4');
            else sb.append('7');
        }

    }

    static void output() throws IOException {
        bw.write(sb.toString());
        bw.flush();
    }  
}

