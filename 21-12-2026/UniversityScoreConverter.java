import java.util.Scanner;

public class UniversityScoreConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double m1 = sc.nextDouble();
        double m2 = sc.nextDouble();
        double m3 = sc.nextDouble();

        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;
        String standing = "";

        if (m1 < 40 || m2 < 40 || m3 < 40 || score < 4.0) {
            standing = "Fail";
        } else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else {
            standing = "Pass";
        }

        System.out.println("Percentage: " + percentage + "% | Score: " + score + "/10 | Standing: " + standing);

        sc.close();
    }
}