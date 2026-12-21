// https://www.acmicpc.net/problem/1799
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static int[][] map;
    static boolean[] diagonal1, diagonal2;
    static int[] max = new int[2];

    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        n = Integer.parseInt(bf.readLine());

        map = new int[n][n];
        diagonal1 = new boolean[2 * n - 1];
        diagonal2 = new boolean[2 * n - 1];

        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(bf.readLine());

            for(int j = 0; j < n; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        dfs(0, 0, 0);
        dfs(0, 0, 1);

        System.out.println(max[0] + max[1]);
    }

    static void dfs(int idx, int cnt, int color) {
        max[color] = Math.max(max[color], cnt);

        for(int i = idx; i < n * n; i++) {
            int x = i / n;
            int y = i % n;

            if((x + y) % 2 != color)
                continue;

            if(map[x][y] == 0)
                continue;

            if(diagonal1[x + y] || diagonal2[x - y + n - 1])
                continue;

            diagonal1[x + y] = true;
            diagonal2[x - y + n - 1] = true;

            dfs(i + 1, cnt + 1, color);

            diagonal1[x + y] = false;
            diagonal2[x - y + n - 1] = false;
        }
    }
}