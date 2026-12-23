/*
Spiral Clockwise 3x3 Warehouse Shelf Walk
Scenario

Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise 
inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.

1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. Output: Print all 9 visited bin numbers in spiral order.

Problem Requirement
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
Sample Input
3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
*/


public class Main {
    public static void main(String[] args) {
        int[][] grid = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        int top = 0, bottom = 2, left = 0, right = 2;
        int[] ans = new int[9];
        int idx = 0;

        while (top <= bottom && left <= right) {
            // Top
            for (int i = left; i <= right; i++)
                ans[idx++] = grid[top][i];
            top++;

            // Right 
            for (int i = top; i <= bottom; i++)
                ans[idx++] = grid[i][right];
            right--;

            // Bottom 
            if (top <= bottom) {
                for (int i = right; i >= left; i--)
                    ans[idx++] = grid[bottom][i];
                bottom--;
            }
            // Left
            if (left <= right) {
                for (int i = bottom; i >= top; i--)
                    ans[idx++] = grid[i][left];
                left++;
            }
        }

        System.out.print("Spiral Order: [");
        for (int i = 0; i < idx; i++) {
            System.out.print(ans[i]);
            if (i < idx - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
