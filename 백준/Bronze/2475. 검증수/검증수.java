import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        
        int result = 0;
        int n = st.countTokens();
        
        for(int i = 0; i < n; i++) {
            int a = Integer.parseInt(st.nextToken());
            int temp = (a * a) % 10;
            result += temp;
        }

        System.out.print(result % 10);
    }
}