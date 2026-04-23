import java.util.*;

public class Q11_DaysConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int days = sc.nextInt();

        int years = days / 365;
        days = days % 365;

        int weeks = days / 7;
        days = days % 7;

        System.out.println(years + " " + weeks + " " + days);
    }
}