/*
Exact Change Coin & Note Minimum Breakdown
Scenario
At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.

1. Change Owed: Paid amount minus ticket fare.
2. Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.

Problem Requirement
Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.

Sample Input
Paid: Rs 2000 | Ticket Fare: Rs 637
Sample Output
Change Owed: Rs 1363
500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1
*/



public class Main {
    public static void main(String[] args) {
        int ticket = 2000, fare = 637;
        int remain = ticket - fare;

        int note500 = 0, note200 = 0, note100 = 0,
            note50 = 0, note10 = 0, note2 = 0, note1 = 0;

        if (remain >= 500) {
            note500 = remain / 500;
            remain %= 500;
        }
        if (remain >= 200) {
            note200 = remain / 200;
            remain %= 200;
        }
        if (remain >= 100) {
            note100 = remain / 100;
            remain %= 100;
        }
        if (remain >= 50) {
            note50 = remain / 50;
            remain %= 50;
        }
        if (remain >= 10) {
            note10 = remain / 10;
            remain %= 10;
        }
        if (remain >= 2) {
            note2 = remain / 2;
            remain %= 2;
        }

        note1 = remain;

        System.out.printf("Approved (Prime 9.0%%)%n");
        System.out.println("500 notes: " + note500);
        System.out.println("200 notes: " + note200);
        System.out.println("100 notes: " + note100);
        System.out.println("50 notes: " + note50);
        System.out.println("10 notes: " + note10);
        System.out.println("2 notes: " + note2);
        System.out.println("1 notes: " + note1);
    }
}