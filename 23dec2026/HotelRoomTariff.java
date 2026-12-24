
import java.util.Scanner;

class HotelTariff {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak season (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = sc.nextBoolean();

        int rate = 0;

        if (room == 'S')
            rate = 2500;
        else if (room == 'D')
            rate = 4000;
        else if (room == 'U')
            rate = 7000;
        else {
            System.out.println("Invalid room");
            sc.close();
            return;
        }

        // Peak season charge
        if (peak)
            rate += rate * 25 / 100;

        // Extra charges
        if (weekend)
            rate += 500;

        if (breakfast)
            rate += 350;

        double total = rate * nights;

        System.out.println("Nightly Rate: Rs " + rate);
        System.out.println("3-Night Total: Rs " + total);

        sc.close();
    }
}
