import java.util.Scanner;

public class ParcelPriorityAssigner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String fragile = sc.next();
        String perishable = sc.next();
        String express = sc.next();
        double distance = sc.nextDouble();

        int score = 0;

        if (fragile.equalsIgnoreCase("Yes")) {
            score = score + 40;
        }
        if (perishable.equalsIgnoreCase("Yes")) {
            score = score + 50;
        }
        if (express.equalsIgnoreCase("Yes")) {
            score = score + 30;
        }
        if (distance > 200) {
            score = score + 20;
        }

        String tier = "";
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);

        sc.close();
    }
}