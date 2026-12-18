/*
Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
1. Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
2. Year Rollover: December 31 moves to 01-01 of (year + 1).
Problem Requirement
Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
Sample Input
Current Date: 28-02-2024
Sample Output
Next Date: 29-02-2024
*/

public class Main {
    public static void main(String[] args) {
        int day = 28, month = 2, year = 2024;

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))
            daysInMonth[1] = 29;

        day++;

        if (day > daysInMonth[month - 1]) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%d%n", day, month, year);
    }
}