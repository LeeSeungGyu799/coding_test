import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;

public class Main {
    static char[][] map = new char[8][8];
    static int[][] dir = {
        {-1, -1}, {-1, 0}, {-1, 1},
        {0, -1},  {0, 0},  {0, 1},
        {1, -1},  {1, 0},  {1, 1}
    };
    static boolean[][][] visited = new boolean[8][8][9];

    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        for (int i = 0; i < 8; i++) {
            map[i] = bf.readLine().toCharArray();
        }

        System.out.println(bfs());
    }

    static int bfs() {
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{7, 0, 0});
        visited[7][0][0] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int x = cur[0];
            int y = cur[1];
            int t = cur[2];

            if ((x == 0 && y == 7) || t == 8)
                return 1;

            for (int[] d : dir) {
                int nx = x + d[0];
                int ny = y + d[1];

                if (nx < 0 || nx >= 8 || ny < 0 || ny >= 8)
                    continue;

                if (visited[nx][ny][t + 1])
                    continue;

                if (isWall(nx, ny, t))
                    continue;

                if (isWall(nx, ny, t + 1))
                    continue;

                visited[nx][ny][t + 1] = true;
                q.offer(new int[]{nx, ny, t + 1});
            }
        }

        return 0;
    }

    static boolean isWall(int x, int y, int t) {
        return x - t >= 0 && map[x - t][y] == '#';
    }
}