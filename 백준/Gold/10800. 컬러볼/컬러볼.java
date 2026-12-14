import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static class Ball {
        int idx, color, size;

        Ball(int idx, int color, int size) {
            this.idx = idx;
            this.color = color;
            this.size = size;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());

        Ball[] balls = new Ball[n];
        int[] colorSum = new int[n + 1];
        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            int c = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());

            balls[i] = new Ball(i, c, s);
        }

        Arrays.sort(balls, (a, b) -> Integer.compare(a.size, b.size));

        int total = 0;
        int j = 0;

        for (int i = 0; i < n; i++) {
            Ball cur = balls[i];

            while (j < i && balls[j].size < cur.size) {
                total += balls[j].size;
                colorSum[balls[j].color] += balls[j].size;
                j++;
            }

            answer[cur.idx] = total - colorSum[cur.color];
        }

        for (int i = 0; i < n; i++) {
            sb.append(answer[i]).append('\n');
        }

        System.out.print(sb);
    }
}