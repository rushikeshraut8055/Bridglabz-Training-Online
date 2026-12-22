
public class RoadTripFuelCalculator {
    public static void main(String[] args) {

        double distance = 240.0;
        double mileage = 16.0;
        double petrolPrice = 96.00;

        int friends = 4;

        double fuelNeeded = distance / mileage;

        double totalCost = fuelNeeded * petrolPrice;

        double share = totalCost / friends;

        System.out.printf("Fuel Needed     : %.2f L%n", fuelNeeded);
        System.out.printf("Total Fuel Cost : Rs %.2f%n", totalCost);
        System.out.printf("Share Per Head  : Rs %.2f%n", share);
    }
}
