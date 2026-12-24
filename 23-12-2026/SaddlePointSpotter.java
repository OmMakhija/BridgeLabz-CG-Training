import java.util.Scanner;

public class SaddlePointSpotter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        boolean found = false;

        for (int i = 0; i < 3; i++) {
            
            int rowMin = grid[i][0];
            int colIndex = 0;

            for (int j = 1; j < 3; j++) {
                if (grid[i][j] < rowMin) {
                    rowMin = grid[i][j];
                    colIndex = j;
                }
            }

           
            boolean isColMax = true;
            for (int k = 0; k < 3; k++) {
                if (grid[k][colIndex] > rowMin) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + rowMin + " at (Row " + (i + 1) + ", Col " + (colIndex + 1) + ")");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found.");
        }

        sc.close();
    }
}