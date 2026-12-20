import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bf.readLine());
        int k = Integer.parseInt(bf.readLine());

        int[] sensor = new int[n];
        StringTokenizer st = new StringTokenizer(bf.readLine());

        for (int i = 0; i < n; i++) {
            sensor[i] = Integer.parseInt(st.nextToken());
        }

        if (k >= n) {
            System.out.println(0);
            return;
        }

        Arrays.sort(sensor);

        int[] diff = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = sensor[i + 1] - sensor[i];
        }

        Arrays.sort(diff);

        int answer = 0;

        for (int i = 0; i < n - k; i++) {
            answer += diff[i];
        }

        System.out.println(answer);
    }
}