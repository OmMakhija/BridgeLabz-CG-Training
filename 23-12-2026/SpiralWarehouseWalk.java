import java.util.Scanner;

public class SpiralWarehouseWalk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int top = 0, bottom = 2, left = 0, right = 2;

        for (int j = left; j <= right; j++) {
            System.out.print(grid[top][j] + " ");
        }
        top++;

        for (int i = top; i <= bottom; i++) {
            System.out.print(grid[i][right] + " ");
        }
        right--;

        for (int j = right; j >= left; j--) {
            System.out.print(grid[bottom][j] + " ");
        }
        bottom--;

        for (int i = bottom; i >= top; i--) {
            System.out.print(grid[i][left] + " ");
        }
        left++;

        System.out.println(grid[top][left]);


    }
}