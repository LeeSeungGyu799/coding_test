// https://www.acmicpc.net/problem/16935
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n, m;
    static int[][] arr;

    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(bf.readLine());
            for (int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        st = new StringTokenizer(bf.readLine());

        for (int i = 0; i < r; i++) {
            int cmd = Integer.parseInt(st.nextToken());
            rotate(cmd);
        }

        StringBuilder sb = new StringBuilder();

        for (int[] row : arr) {
            for (int num : row) {
                sb.append(num).append(" ");
            }
            sb.append("\n");
        }

        System.out.print(sb);
    }

    static void rotate(int cmd) {
        int[][] temp;

        if (cmd == 3 || cmd == 4) {
            temp = new int[m][n];
        } else {
            temp = new int[n][m];
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                switch (cmd) {
                    case 1:
                        temp[n - 1 - i][j] = arr[i][j];
                        break;

                    case 2:
                        temp[i][m - 1 - j] = arr[i][j];
                        break;

                    case 3:
                        temp[j][n - 1 - i] = arr[i][j];
                        break;

                    case 4:
                        temp[m - 1 - j][i] = arr[i][j];
                        break;

                    case 5:
                        if (i < n / 2 && j < m / 2)
                            temp[i][j + m / 2] = arr[i][j];
                        else if (i < n / 2)
                            temp[i + n / 2][j] = arr[i][j];
                        else if (j >= m / 2)
                            temp[i][j - m / 2] = arr[i][j];
                        else
                            temp[i - n / 2][j] = arr[i][j];
                        break;

                    case 6:
                        if (i < n / 2 && j < m / 2)
                            temp[i + n / 2][j] = arr[i][j];
                        else if (i >= n / 2 && j < m / 2)
                            temp[i][j + m / 2] = arr[i][j];
                        else if (i >= n / 2)
                            temp[i - n / 2][j] = arr[i][j];
                        else
                            temp[i][j - m / 2] = arr[i][j];
                        break;
                }
            }
        }

        arr = temp;
        n = arr.length;
        m = arr[0].length;
    }
}