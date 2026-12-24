import java.util.Scanner;

public class GridRowZeroCleaner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        boolean[] zeroRow = new boolean[3];
        boolean[] zeroCol = new boolean[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == 0) {
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }

       
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (zeroRow[i] || zeroCol[j]) {
                    grid[i][j] = 0;
                }
            }
        }

      
        for (int i = 0; i < 3; i++) {
            System.out.println("[" + grid[i][0] + ", " + grid[i][1] + ", " + grid[i][2] + "]");
        }

        sc.close();
    }
}