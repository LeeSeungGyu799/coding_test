import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int a = 0;
        int b = 0;
        
        a = Integer.parseInt(st.nextToken());
        b = Integer.parseInt(st.nextToken());
        
        
        int answer = a * a - (b * b);

        System.out.print(answer);
    }
}