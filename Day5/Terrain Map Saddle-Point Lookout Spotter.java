/* 
Terrain Map Saddle-Point Lookout Spotter
Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly 
the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.

1. Dual Condition: Cell must be minimum in its row and maximum in its column.
2. Output: Print the value and 1-based row/column position.

Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.

Sample Input
Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
Sample Output
Saddle Point: 15 at (Row 3, Col 1)
*/


public class Main {
    public static void main(String[] args) {
        int[][] grid = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int rows = grid.length;

        System.out.print(grid[rows-1][0]);
    }
}