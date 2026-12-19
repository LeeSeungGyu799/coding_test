import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(bf.readLine());
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(bf.readLine());
        }

        Arrays.sort(arr);

        int g = arr[1] - arr[0];

        for (int i = 2; i < n; i++) {
            g = gcd(g, arr[i] - arr[i - 1]);
        }

        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 2; i <= g / i; i++) {
            if (g % i == 0) {
                set.add(i);
                set.add(g / i);
            }
        }

        set.add(g);

        StringBuilder sb = new StringBuilder();

        for (int num : set) {
            sb.append(num).append(" ");
        }

        System.out.println(sb);
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }

        return a;
    }
}