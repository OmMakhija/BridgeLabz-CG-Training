import java.util.Scanner;

public class TrainArrivalCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String time = sc.next().trim();
        int duration = sc.nextInt();

        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        int totalMinutes = (hour * 60 + minute) + duration;
        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        String hStr = "";
        if (arrivalHour < 10) {
            hStr = "0" + arrivalHour;
        } else {
            hStr = "" + arrivalHour;
        }

        String mStr = "";
        if (arrivalMinute < 10) {
            mStr = "0" + arrivalMinute;
        } else {
            mStr = "" + arrivalMinute;
        }

        if (daysAhead == 0) {
            System.out.println("Arrival Time: " + hStr + ":" + mStr);
        } else if (daysAhead == 1) {
            System.out.println("Arrival Time: " + hStr + ":" + mStr + " (+1 day)");
        } else {
            System.out.println("Arrival Time: " + hStr + ":" + mStr + " (+" + daysAhead + " days)");
        }

        sc.close();
    }
}