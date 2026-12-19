import java.util.Scanner;

public class ClockAngleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Time (HH:MM): ");
        String input = scanner.next().trim();

        String[] parts = input.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid time entered.");
            scanner.close();
            return;
        }

        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
        double minuteAngle = minute * 6.0;

        double angle = Math.abs(hourAngle - minuteAngle);
        if (angle > 180.0) {
            angle = 360.0 - angle;
        }

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n", hour, minute, angle);

        scanner.close();
    }
}