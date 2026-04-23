public class Q66_CallBy {
    static void change(int x) {
        x = 50;
    }

    static void changeArr(int[] arr) {
        arr[0] = 100;
    }

    public static void main(String[] args) {
        int a = 10;
        change(a);
        System.out.println(a);

        int[] arr = {10, 20, 30};
        changeArr(arr);
        System.out.println(arr[0]);
    }
}