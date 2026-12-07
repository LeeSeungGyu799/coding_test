// https://www.acmicpc.net/problem/11000
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(bf.readLine());
        int[][] info = new int[n * 2][2];

        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(bf.readLine());

            info[i * 2][0] = Integer.parseInt(st.nextToken());
            info[i * 2][1] = 1;

            info[i * 2 + 1][0] = Integer.parseInt(st.nextToken());
            info[i * 2 + 1][1] = -1;
        }

        Arrays.sort(info, (a,b) -> {
            if(a[0] == b[0])
                return Integer.compare(a[1], b[1]);
            else
                return Integer.compare(a[0], b[0]);
        });

        int cnt = 0;
        int answer = 0;

        for(int i = 0; i < n * 2; i++) {
            cnt += info[i][1];
            answer = Math.max(answer, cnt);
        }

        System.out.print(answer);
    }
}