import java.util.*;

public class Q69_TowerOfHanoi {
    static void toh(int n, char s, char d, char h) {
        if (n == 1) {
            System.out.println(s + " -> " + d);
            return;
        }

        toh(n - 1, s, h, d);
        System.out.println(s + " -> " + d);
        toh(n - 1, h, d, s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        toh(n, 'A', 'C', 'B');
    }
}