import java.util.*;

public class Q78_StringCompressionAlt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        StringBuilder res = new StringBuilder();

        int count = 1;

        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1))
                count++;
            else {
                res.append(s.charAt(i - 1));
                if (count > 1)
                    res.append(count);
                count = 1;
            }
        }

        System.out.println(res.toString());
    }
}