import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        String grade = bf.readLine();

        if (grade.equals("F")) {
            System.out.println("0.0");
            return;
        }

        double score = 'E' - grade.charAt(0);

        if (grade.charAt(1) == '+') score += 0.3;
        else if (grade.charAt(1) == '-') score -= 0.3;

        System.out.printf("%.1f", score);
    }
}