import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int n, k;
    static int[] dist = new int[100001];
    static int[] count = new int[100001];

    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        Arrays.fill(dist, -1);

        ArrayDeque<Integer> q = new ArrayDeque<>();
        q.offer(n);
        dist[n] = 0;
        count[n] = 1;

        while (!q.isEmpty()) {
            int cur = q.poll();

            if (cur == k) break;

            int[] next = {cur - 1, cur + 1, cur * 2};

            for (int nx : next) {
                if (nx < 0 || nx > 100000) continue;

                if (dist[nx] == -1) {
                    dist[nx] = dist[cur] + 1;
                    count[nx] = count[cur];
                    q.offer(nx);
                } else if (dist[nx] == dist[cur] + 1) {
                    count[nx] += count[cur];
                }
            }
        }

        System.out.println(dist[k]);
        System.out.println(count[k]);
    }
}