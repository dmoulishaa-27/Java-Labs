import java.util.*;

class Main {
    public static String makeGood(String s) {
        Stack<Character> st = new Stack<>();

        for (char c : s.toCharArray()) {
            if (!st.isEmpty() && Math.abs(st.peek() - c) == 32)
                st.pop();
            else
                st.push(c);
        }

        String ans = "";
        for (char c : st)
            ans += c;

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(makeGood(s));
    }
}
