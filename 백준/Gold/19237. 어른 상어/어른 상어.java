import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n, m, k;
    static int alive;
    static int[][] owner, smell;
    static Shark[] sharks;
    static int[][][] priority;

    static int[][] dir = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    static class Shark {
        int x, y, d;
        boolean alive = true;

        Shark(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        alive = m;
        sharks = new Shark[m + 1];
        owner = new int[n][n];
        smell = new int[n][n];
        priority = new int[m + 1][4][4];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(bf.readLine());

            for (int j = 0; j < n; j++) {
                int num = Integer.parseInt(st.nextToken());

                if (num == 0) continue;

                sharks[num] = new Shark(i, j);
                owner[i][j] = num;
                smell[i][j] = k;
            }
        }

        st = new StringTokenizer(bf.readLine());

        for (int i = 1; i <= m; i++) {
            sharks[i].d = Integer.parseInt(st.nextToken()) - 1;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 0; j < 4; j++) {
                st = new StringTokenizer(bf.readLine());

                for (int l = 0; l < 4; l++) {
                    priority[i][j][l] =
                        Integer.parseInt(st.nextToken()) - 1;
                }
            }
        }

        if (alive == 1) {
            System.out.println(0);
            return;
        }

        for (int time = 1; time <= 1000; time++) {
            move();
            decreaseSmell();
            spreadSmell();

            if (alive == 1) {
                System.out.println(time);
                return;
            }
        }

        System.out.println(-1);
    }

    static void move() {
        int[][] next = new int[n][n];

        for (int i = 1; i <= m; i++) {
            Shark s = sharks[i];

            if (!s.alive) continue;

            int nd = -1;
            int ownDir = -1;

            for (int d : priority[i][s.d]) {
                int nx = s.x + dir[d][0];
                int ny = s.y + dir[d][1];

                if (!isValid(nx, ny)) continue;

                if (smell[nx][ny] == 0) {
                    nd = d;
                    break;
                }

                if (owner[nx][ny] == i && ownDir == -1) {
                    ownDir = d;
                }
            }

            if (nd == -1) nd = ownDir;

            int nx = s.x + dir[nd][0];
            int ny = s.y + dir[nd][1];

            if (next[nx][ny] != 0) {
                s.alive = false;
                alive--;
                continue;
            }

            next[nx][ny] = i;

            s.x = nx;
            s.y = ny;
            s.d = nd;
        }
    }

    static void decreaseSmell() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (smell[i][j] > 0) {
                    smell[i][j]--;

                    if (smell[i][j] == 0) {
                        owner[i][j] = 0;
                    }
                }
            }
        }
    }

    static void spreadSmell() {
        for (int i = 1; i <= m; i++) {
            Shark s = sharks[i];

            if (!s.alive) continue;

            owner[s.x][s.y] = i;
            smell[s.x][s.y] = k;
        }
    }

    static boolean isValid(int x, int y) {
        return x >= 0 && x < n && y >= 0 && y < n;
    }
}