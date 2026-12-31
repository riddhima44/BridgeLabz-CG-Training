// Spiral Clockwise 3x3 Warehouse Shelf Walk
// Scenario
// Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
// Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
// 1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
// 2. Output: Print all 9 visited bin numbers in spiral order.
// Problem Requirement
// Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
// Sample Input


// 3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output


// Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]

import java.util.Scanner;
import java.util.Arrays;

public class SpiralMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter 3x3 Grid:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int top = 0, bottom = 2;
        int left = 0, right = 2;

        int[] result = new int[9];
        int k = 0;

        while (top <= bottom && left <= right) {

            // Print top row
            for (int i = left; i <= right; i++) {
                result[k++] = arr[top][i];
            }
            top++;

            // Print right column
            for (int i = top; i <= bottom; i++) {
                result[k++] = arr[i][right];
            }
            right--;

            // Print bottom row
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result[k++] = arr[bottom][i];
                }
                bottom--;
            }

            // Print left column
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result[k++] = arr[i][left];
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + Arrays.toString(result));
    }
}
