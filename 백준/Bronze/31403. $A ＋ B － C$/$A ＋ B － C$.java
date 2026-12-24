// https://www.acmicpc.net/problem/31403
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        String a = bf.readLine();
        String b = bf.readLine();
        String c = bf.readLine();

        int a2 = Integer.parseInt(a);
        int b2 = Integer.parseInt(b);
        int c2 = Integer.parseInt(c);

        sb.append(a2 + b2 - c2).append("\n");
        sb.append(Integer.parseInt(a + b) - c2);

        System.out.print(sb);
    }
}