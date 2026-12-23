import java.util.*;

class Main {
    static String removeOuter(String s) {
        String ans = "";
        int count = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (count > 0) ans += c;
                count++;
            } else {
                count--;
                if (count > 0) ans += c;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(removeOuter(s));
    }
}
