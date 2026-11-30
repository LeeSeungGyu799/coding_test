// https://www.acmicpc.net/problem/2696
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        // st = new StringTokenizer(bf.readLine());
        // int n = Integer.parseInt(st.nextToken());

        // 여기에 풀이를 작성하세요.

        int t = Integer.parseInt(bf.readLine());
        for(int tc = 0; tc < t; tc++) {
int m = Integer.parseInt(bf.readLine());

            PriorityQueue<Integer> maxHeap =
                    new PriorityQueue<>(Collections.reverseOrder());
            PriorityQueue<Integer> minHeap =
                    new PriorityQueue<>();

            sb.append((m + 1) / 2).append("\n");

            st = new StringTokenizer(bf.readLine());
            int cnt = 0;

            for (int i = 0; i < m; i++) {
                if (!st.hasMoreTokens())
                    st = new StringTokenizer(bf.readLine());

                int num = Integer.parseInt(st.nextToken());

                if (maxHeap.size() == minHeap.size())
                    maxHeap.offer(num);
                else
                    minHeap.offer(num);

                if (!minHeap.isEmpty() && maxHeap.peek() > minHeap.peek()) {
                    int a = maxHeap.poll();
                    int b = minHeap.poll();

                    maxHeap.offer(b);
                    minHeap.offer(a);
                }

                if (i % 2 == 0) {
                    sb.append(maxHeap.peek()).append(" ");
                    cnt++;

                    if (cnt % 10 == 0)
                        sb.append("\n");
                }
            }

            if (cnt % 10 != 0)
                sb.append("\n");
        }

        System.out.print(sb);
    }
}
