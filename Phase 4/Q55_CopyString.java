import java.util.*;

public class Q55_CopyString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char[] arr = s.toCharArray();

        char[] copy = new char[arr.length];

        for (int i = 0; i < arr.length; i++)
            copy[i] = arr[i];

        String result = new String(copy);

        System.out.println(result);
    }
}