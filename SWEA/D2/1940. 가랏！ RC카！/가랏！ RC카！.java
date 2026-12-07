import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(bf.readLine());

        for (int tc = 1; tc <= T; tc++) {
            int n = Integer.parseInt(bf.readLine());
            int speed = 0;
            int distance = 0;

            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(bf.readLine());
                int command = Integer.parseInt(st.nextToken());

                if (command == 1) {
                    speed += Integer.parseInt(st.nextToken());
                } else if (command == 2) {
                    speed -= Integer.parseInt(st.nextToken());
                    speed = Math.max(0, speed);
                }

                distance += speed;
            }

            sb.append("#").append(tc).append(" ")
              .append(distance).append("\n");
        }

        System.out.print(sb);
    }
}