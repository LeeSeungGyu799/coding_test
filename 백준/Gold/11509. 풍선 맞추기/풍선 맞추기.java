import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(bf.readLine());
        int[] arrow = new int[1000001];
        int answer = 0;

        st = new StringTokenizer(bf.readLine());

        for (int i = 0; i < n; i++) {
            int h = Integer.parseInt(st.nextToken());

            if (arrow[h] > 0) {
                arrow[h]--;
            } else {
                answer++;
            }

            arrow[h - 1]++;
        }

        System.out.print(answer);
    }
}