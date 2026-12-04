// https://www.acmicpc.net/problem/2504
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        // st = new StringTokenizer(bf.readLine());
        // int n = Integer.parseInt(st.nextToken());

        // 여기에 풀이를 작성하세요.
        String s = bf.readLine();
        int answer = 0;
        int temp = 1;
        ArrayDeque<Character> stack = new ArrayDeque<>();
        char prev = 0;

        for(int i = 0; i < s.length(); i++) {
            char target = s.charAt(i);
            if(target == '(') {
                stack.push(target);
                temp *= 2;
                prev = '(';
            } else if (target == '[') {
                stack.push(target);
                temp *= 3;
                prev = '[';
            } else if (target == ')') {
                if(stack.isEmpty() || stack.peek() != '(') {
                    answer = 0;
                    break;
                }
                
                if(prev == '(')
                    answer += temp;
                
                stack.pop();
                temp /= 2;
                prev = ')';
            } else if (target == ']') {
                if(stack.isEmpty() || stack.peek() != '[') {
                    answer = 0;
                    break;
                }
                
                if(prev == '[')
                    answer += temp;
                
                stack.pop();
                temp /= 3;
                prev = ']';
            }
        }

        if(stack.isEmpty()) {
            System.out.println(answer);
        } else 
            System.out.println(0);
        
    }
}
