
public class EggCartonPacking {
    public static void main(String[] args) {

        int totalEggs = 149;
        int eggsPerTray = 12;

        int fullTrays = totalEggs / eggsPerTray;

        int leftoverEggs = totalEggs % eggsPerTray;

        System.out.println("Total Eggs     : " + totalEggs);
        System.out.println("Full Trays (12): " + fullTrays);
        System.out.println("Leftover Eggs  : " + leftoverEggs);
    }
}
