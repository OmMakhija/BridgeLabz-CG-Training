import java.util.Scanner;

public class FloorPlanRotator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

       
        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 3; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        for (int i = 0; i < 3; i++) {
            int temp = grid[i][0];
            grid[i][0] = grid[i][2];
            grid[i][2] = temp;
        }

        System.out.println("Rotated 90 Clockwise:");
        for (int i = 0; i < 3; i++) {
            System.out.println("[" + grid[i][0] + ", " + grid[i][1] + ", " + grid[i][2] + "]");
        }

    }
}