import java.util.Scanner;

public class AccessRights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();

        String view = "No";
        String edit = "No";
        String delete = "No";

        if (code == 0) {
            view = "No";
            edit = "No";
            delete = "No";
        } else if (code == 1) {
            view = "Yes";
            edit = "No";
            delete = "No";
        } else if (code == 2) {
            view = "No";
            edit = "Yes";
            delete = "No";
        } else if (code == 3) {
            view = "Yes";
            edit = "Yes";
            delete = "No";
        } else if (code == 4) {
            view = "No";
            edit = "No";
            delete = "Yes";
        } else if (code == 5) {
            view = "Yes";
            edit = "No";
            delete = "Yes";
        } else if (code == 6) {
            view = "No";
            edit = "Yes";
            delete = "Yes";
        } else if (code == 7) {
            view = "Yes";
            edit = "Yes";
            delete = "Yes";
        } else {
            System.out.println("Invalid permission code.");
            sc.close();
            return;
        }

        System.out.println("Code " + code + " -> View: " + view + " | Edit: " + edit + " | Delete: " + delete);

        sc.close();
    }
}