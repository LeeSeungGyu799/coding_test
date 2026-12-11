// https://www.acmicpc.net/problem/3015
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bf.readLine());
        ArrayDeque<int[]> stack = new ArrayDeque<>();
        long answer = 0;

        for (int i = 0; i < n; i++) {
            int h = Integer.parseInt(bf.readLine());
            int cnt = 1;

            while (!stack.isEmpty() && stack.peek()[0] < h) {
                answer += stack.pop()[1];
            }

            if (!stack.isEmpty() && stack.peek()[0] == h) {
                int same = stack.pop()[1];
                answer += same;
                cnt += same;
            }

            if (!stack.isEmpty()) {
                answer++;
            }

            stack.push(new int[]{h, cnt});
        }

        System.out.println(answer);
    }
}