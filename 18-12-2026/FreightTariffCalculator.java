import java.util.Scanner;

public class FreightTariffCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Zone (N/S/E/W): ");
        char zone = scanner.next().trim().toUpperCase().charAt(0);

        System.out.print("Weight (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Hazardous (Yes/No): ");
        String hazardousInput = scanner.next().trim();

        System.out.print("Priority (Yes/No): ");
        String priorityInput = scanner.next().trim();

        double ratePerKg = 0.0;
        if (zone == 'N') {
            ratePerKg = 12.0;
        } else if (zone == 'S') {
            ratePerKg = 15.0;
        } else if (zone == 'E') {
            ratePerKg = 18.0;
        } else if (zone == 'W') {
            ratePerKg = 14.0;
        } else {
            System.out.println("Invalid zone entered.");
            scanner.close();
            return;
        }

        double zoneBaseCharge = weight * ratePerKg;

        double heavyFee = 0.0;
        if (weight > 50) {
            heavyFee = zoneBaseCharge * 0.10;
        } else {
            heavyFee = 0.0;
        }

        double hazardFee = 0.0;
        if (hazardousInput.equalsIgnoreCase("Yes")) {
            hazardFee = 500.00;
        } else {
            hazardFee = 0.0;
        }

        double combinedTotal = zoneBaseCharge + heavyFee + hazardFee;

        double finalTotal = 0.0;
        if (priorityInput.equalsIgnoreCase("Yes")) {
            finalTotal = combinedTotal * 1.25;
        } else {
            finalTotal = combinedTotal;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", zoneBaseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", finalTotal);

        scanner.close();
    }
}
