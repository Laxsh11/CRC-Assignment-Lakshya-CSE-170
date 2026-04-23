import java.util.*;

public class Q56_ConcatString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        char[] res = new char[a.length + b.length];

        int k = 0;

        for (int i = 0; i < a.length; i++)
            res[k++] = a[i];

        for (int i = 0; i < b.length; i++)
            res[k++] = b[i];

        String result = new String(res);

        System.out.println(result);
    }
}