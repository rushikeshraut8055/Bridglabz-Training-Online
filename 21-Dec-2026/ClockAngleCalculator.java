
public class ClockAngleCalculator {
    public static void main(String[] args) {

        int hour = 3;
        int minute = 30;

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        double difference = Math.abs(hourAngle - minuteAngle);

        double smallerAngle = difference;

        if (difference > 180) {
            smallerAngle = 360 - difference;
        }

        System.out.printf(
            "Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
            hour, minute, smallerAngle
        );
    }
}
