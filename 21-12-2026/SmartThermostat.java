import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char season = sc.next().toUpperCase().charAt(0);
        double temp = sc.nextDouble();

        String seasonName = "";
        String mode = "";

        if (season == 'S') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23 && temp <= 28) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }
        } else if (season == 'W') {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
            } else if (temp >= 16 && temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }
        } else {
            System.out.println("Invalid season entered.");
        }

        System.out.println("Season: " + seasonName + " | Temp: " + (int) temp + " C -> Mode: " + mode);

        sc.close();
    }
}