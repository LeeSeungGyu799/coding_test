import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[][] lines;

    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        n = Integer.parseInt(bf.readLine());
        lines = new int[n][2];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(bf.readLine());
            lines[i][0] = Integer.parseInt(st.nextToken());
            lines[i][1] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(lines, (a, b) -> Integer.compare(a[0], b[0]));

        int start = lines[0][0];
        int end = lines[0][1];
        int answer = 0;

        for (int i = 1; i < n; i++) {
            int x = lines[i][0];
            int y = lines[i][1];

            if (x <= end) {
                end = Math.max(end, y);
            } else {
                answer += end - start;
                start = x;
                end = y;
            }
        }

        answer += end - start;

        System.out.print(answer);
    }
}