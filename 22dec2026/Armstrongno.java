public class Armstrongno {
    public static void main(String[] args) {

        int[] numbers = {153, 240, 370};

        for (int num : numbers) {

            int original = num;
            int total = 0;

            while (num > 0) {

                int digit = num % 10;
                total = total + digit * digit * digit;

                num = num / 10;
            }

            if (total == original) {
                System.out.println(original + " -> Special Match");
            } else {
                System.out.println(original + " -> Regular");
            }
        }
    }
}