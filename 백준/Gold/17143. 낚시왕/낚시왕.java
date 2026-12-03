
// https://www.acmicpc.net/problem/17143
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n, m, sharkNum;
    static int[][] dir = { { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 } };
    static Shark[] shark;

    static class Shark {
        int x, y, s, d, z;

        Shark(int x, int y, int s, int d, int z) {
            this.x = x - 1;
            this.y = y - 1;
            this.s = s;
            this.d = d - 1;
            this.z = z;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        // st = new StringTokenizer(bf.readLine());
        // int n = Integer.parseInt(st.nextToken());

        // 여기에 풀이를 작성하세요.
        st = new StringTokenizer(bf.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        sharkNum = Integer.parseInt(st.nextToken());

        shark = new Shark[sharkNum];
        for (int i = 0; i < sharkNum; i++) {
            st = new StringTokenizer(bf.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());
            int d = Integer.parseInt(st.nextToken());
            int z = Integer.parseInt(st.nextToken());
            shark[i] = new Shark(x, y, s, d, z);
        }

        int result = 0;
        for (int manPos = 0; manPos < m; manPos++) {
            result += catchFish(manPos);
            moveFish();
            eatFish();
        }

        System.out.print(result);
    }

    public static int catchFish(int manPos) {
        int min = n + 1;
        int result = -1;
        for (int i = 0; i < sharkNum; i++) {
            if (shark[i] == null) {
                continue;
            }

            if (shark[i].y == manPos && shark[i].x < min) {
                min = shark[i].x;
                result = i;
            }
        }

        if (result == -1)
            return 0;
        int answer = shark[result].z;
        shark[result] = null;

        return answer;
    }

    public static void moveFish() {
        for (int i = 0; i < sharkNum; i++) {
            if (shark[i] == null)
                continue;
            Shark targetShark = shark[i];
            int toGo = shark[i].s;

            if (targetShark.d == 0 || targetShark.d == 1) {
                toGo %= 2 * (n - 1);
            } else {
                toGo %= 2 * (m - 1);
            }

            while (toGo > 0) {
                int nx = targetShark.x + dir[targetShark.d][0];
                int ny = targetShark.y + dir[targetShark.d][1];

                if (nx < 0 || nx >= n || ny < 0 || ny >= m) {
                    if (targetShark.d == 0)
                        targetShark.d = 1;
                    else if (targetShark.d == 1)
                        targetShark.d = 0;
                    else if (targetShark.d == 2)
                        targetShark.d = 3;
                    else
                        targetShark.d = 2;

                    continue;
                }

                targetShark.x = nx;
                targetShark.y = ny;

                toGo--;
            }
        }
    }

    public static void eatFish() {
        int[][] map = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                map[i][j] = -1;
            }
        }

        for (int i = 0; i < sharkNum; i++) {
            if (shark[i] == null)
                continue;

            int x = shark[i].x;
            int y = shark[i].y;

            if (map[x][y] == -1)
                map[x][y] = i;
            else {
                int prev = map[x][y];
                if (shark[prev].z > shark[i].z)
                    shark[i] = null;
                else {
                    shark[prev] = null;
                    map[x][y] = i;
                }
            }
        }
    }
}
