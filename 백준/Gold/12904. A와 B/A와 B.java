// https://www.acmicpc.net/problem/12904
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        // st = new StringTokenizer(bf.readLine());
        // int n = Integer.parseInt(st.nextToken());

        // 여기에 풀이를 작성하세요.
        String s = bf.readLine();
        StringBuilder t = new StringBuilder(bf.readLine());
        
        while(t.length() > s.length()) {
            char last = t.charAt(t.length() - 1);
            t.deleteCharAt(t.length() - 1);

            if(last == 'B') {
                t.reverse();
            }
        }
        int answer = 0;

        if(s.equals(t.toString()))
            answer = 1;
        System.out.println(answer);
    }
}
