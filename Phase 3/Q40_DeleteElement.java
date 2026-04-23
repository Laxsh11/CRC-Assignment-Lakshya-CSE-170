import java.util.*;

public class Q40_DeleteElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int pos = sc.nextInt();

        for (int i = pos; i < n - 1; i++)
            arr[i] = arr[i + 1];

        for (int i = 0; i < n - 1; i++)
            System.out.print(arr[i] + " ");
    }
}