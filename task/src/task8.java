public class task8 {

    static void generate(int n, int k, int[] arr, int index) {
        if (index == n) {
            for (int i = 0; i < n; i++)
                System.out.print(arr[i] + " ");
            System.out.println();
            return;
        }

        for (int i = 1; i <= k; i++) {
            arr[index] = i;
            generate(n, k, arr, index + 1);
        }
    }

    public static void main(String[] args) {
        int n = 2;
        int k = 3;

        int[] arr = new int[n];
        generate(n, k, arr, 0);
    }
}