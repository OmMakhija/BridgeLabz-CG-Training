import java.util.Scanner;

public class BestProfitStreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] profits = new int[n];

        for (int i = 0; i < n; i++) {
            profits[i] = sc.nextInt();
        }

        int currentStreak = profits[0];
        int bestTotal = profits[0];

        for (int i = 1; i < n; i++) {
            if (profits[i] > currentStreak + profits[i]) {
                currentStreak = profits[i];
            } else {
                currentStreak = currentStreak + profits[i];
            }

            if (currentStreak > bestTotal) {
                bestTotal = currentStreak;
            }
        }

        System.out.println("Best Unbroken Streak Total: " + bestTotal);

        sc.close();
    }
}