// https://www.acmicpc.net/problem/1339
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bf.readLine());
        int[] weight = new int[26];

        for (int i = 0; i < n; i++) {
            String s = bf.readLine();
            int digit = 1;

            for (int j = s.length() - 1; j >= 0; j--) {
                weight[s.charAt(j) - 'A'] += digit;
                digit *= 10;
            }
        }

        Arrays.sort(weight);

        int answer = 0;
        int num = 9;

        for (int i = 25; i >= 0; i--) {
            if (weight[i] == 0) break;
            answer += weight[i] * num--;
        }

        System.out.println(answer);
    }
}