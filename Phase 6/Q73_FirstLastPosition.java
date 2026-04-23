import java.util.*;

public class Q73_FirstLastPosition {
    static int first(int[] arr, int x) {
        int l = 0, r = arr.length - 1, res = -1;

        while (l <= r) {
            int mid = (l + r) / 2;

            if (arr[mid] == x) {
                res = mid;
                r = mid - 1;
            } else if (arr[mid] < x)
                l = mid + 1;
            else
                r = mid - 1;
        }

        return res;
    }

    static int last(int[] arr, int x) {
        int l = 0, r = arr.length - 1, res = -1;

        while (l <= r) {
            int mid = (l + r) / 2;

            if (arr[mid] == x) {
                res = mid;
                l = mid + 1;
            } else if (arr[mid] < x)
                l = mid + 1;
            else
                r = mid - 1;
        }

        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int x = sc.nextInt();

        System.out.println(first(arr, x) + " " + last(arr, x));
    }
}