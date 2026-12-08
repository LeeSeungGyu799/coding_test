import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bf.readLine());
        int k = 0;
        int len = 3;

        while (len < n) {
            k++;
            len = len * 2 + k + 3;
        }

        System.out.println(solve(n, k, len));
    }

    static char solve(int n, int k, int len) {
        if (k == 0)
            return n == 1 ? 'm' : 'o';

        int mid = k + 3;
        int left = (len - mid) / 2;

        if (n <= left)
            return solve(n, k - 1, left);

        else if (n <= left + mid)
            return n == left + 1 ? 'm' : 'o';

        else
            return solve(n - left - mid, k - 1, left);
    }
}