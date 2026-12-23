import java.util.ArrayList;

public class rangeprimebadgeprinter {
    public static void main(String[] args) {

        int start = 10;
        int end = 30;

        ArrayList<Integer> primes = new ArrayList<>();
        int count = 0;

        for (int num = start; num <= end; num++) {

            boolean isPrime = true;

            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                primes.add(num);
                count++;
            }
        }

        System.out.println("Primes (10-30): " + primes);
        System.out.println("Count: " + count);
    }
}