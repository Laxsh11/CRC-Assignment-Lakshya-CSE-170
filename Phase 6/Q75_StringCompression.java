import java.util.*;

public class Q75_StringCompression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String res = "";

        int count = 1;

        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1))
                count++;
            else {
                res += s.charAt(i - 1);
                if (count > 1)
                    res += count;
                count = 1;
            }
        }

        System.out.println(res);
    }
}