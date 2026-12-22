
import java.util.*;

public class Question4 {
    public static void main(String[] args) {

        int[] arr = {3, 1, 3, 2, 1, 3, 4};

        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

        // Count frequency of each jersey number
        for (int i = 0; i < arr.length; i++) {

            if (map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else {
                map.put(arr[i], 1);
            }
        }

        // Print frequency in original order
        for (int key : map.keySet()) {

            System.out.println(key + " -> " +
                               map.get(key) + " player(s)");
        }
    }
}
