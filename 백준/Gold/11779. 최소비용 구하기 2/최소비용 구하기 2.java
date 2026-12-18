import java.io.*;
import java.util.*;

public class Main {
    static class Node {
        int to, cost;

        Node(int to, int cost) {
            this.to = to;
            this.cost = cost;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(bf.readLine());
        int m = Integer.parseInt(bf.readLine());

        ArrayList<Node>[] graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(bf.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            graph[a].add(new Node(b, c));
        }

        st = new StringTokenizer(bf.readLine());
        int start = Integer.parseInt(st.nextToken());
        int end = Integer.parseInt(st.nextToken());

        int[] dist = new int[n + 1];
        int[] prev = new int[n + 1];

        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.cost, b.cost)
        );

        dist[start] = 0;
        pq.offer(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();

            if (cur.cost > dist[cur.to]) continue;
            if (cur.to == end) break;

            for (Node next : graph[cur.to]) {
                int cost = cur.cost + next.cost;

                if (cost < dist[next.to]) {
                    dist[next.to] = cost;
                    prev[next.to] = cur.to;

                    pq.offer(new Node(next.to, cost));
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();

        int cur = end;

        while (cur != 0) {
            path.add(cur);
            cur = prev[cur];
        }

        Collections.reverse(path);

        sb.append(dist[end]).append("\n");
        sb.append(path.size()).append("\n");

        for (int node : path) {
            sb.append(node).append(" ");
        }

        System.out.println(sb);
    }
}