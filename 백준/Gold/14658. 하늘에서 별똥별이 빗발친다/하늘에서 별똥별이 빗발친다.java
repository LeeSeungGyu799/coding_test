import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int l = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[][] star = new int[k][2];

        for (int i = 0; i < k; i++) {
            st = new StringTokenizer(bf.readLine());
            star[i][0] = Integer.parseInt(st.nextToken());
            star[i][1] = Integer.parseInt(st.nextToken());
        }

        int max = 0;

        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++) {
                int x = star[i][0];
                int y = star[j][1];
                int cnt = 0;

                for (int t = 0; t < k; t++) {
                    if (x <= star[t][0] && star[t][0] <= x + l
                            && y <= star[t][1] && star[t][1] <= y + l) {
                        cnt++;
                    }
                }

                max = Math.max(max, cnt);
            }
        }

        System.out.println(k - max);
    }
}