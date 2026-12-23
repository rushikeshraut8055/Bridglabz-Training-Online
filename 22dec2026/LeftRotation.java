
public class LeftRotation {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60};
        int k = 2;

        int n = arr.length;

        k = k % n;

        int[] temp = new int[n];

        int j = 0;

        for (int i = k; i < n; i++) {
            temp[j] = arr[i];
            j++;
        }

        for (int i = 0; i < k; i++) {
            temp[j] = arr[i];
            j++;
        }

        System.out.print("Updated List: ");

        for (int i = 0; i < n; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}
