/*
Combined Access Rights Checker (View, Edit, Delete)
Scenario
At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. 
For example, permission code 5 combines View (1) and Delete (4).
Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
1. Flag Weights: View = 1, Edit = 2, Delete = 4.
2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.

Problem Requirement
Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
Sample Input
Permission Code: 5
Sample Output
Code 5 -> View: Yes | Edit: No | Delete: Yes
*/

public class Main {
    public static void main(String[] args) {
        int code = 5;
        int[] bits = new int[3];

        for (int i = 0; i < 3; i++) 
            bits[i] = (code & (1 << i)) != 0 ? 1 : 0;

        System.out.println("Code " + code + " -> View: " + (bits[0] == 1 ? "Yes" : "No") 
                + " | Edit: " + (bits[1] == 1 ? "Yes" : "No")
                + " | Delete: " + (bits[2] == 1 ? "Yes" : "No"));
    }
}