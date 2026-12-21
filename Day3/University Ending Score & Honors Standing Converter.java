/*
University Ending Score & Honors Standing Converter
At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage 
to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' 
(only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.

Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
1. Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
2. Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.

Problem Requirement
Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.

Sample Input
Marks: 92, 88, 90
Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
*/

public class Main {
    public static void main(String[] args) {
        int first = 92, second = 88, third = 90;

        double percentage = (first + second + third) / 3.0;
        double score = percentage / 10.0;
        String standing;

        if (first < 40 || second < 40 || third < 40) {
            standing = "Fail";
        } else if (score >= 8.5 && first >= 50 && second >= 50 && third >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s", percentage, score, standing);
    }
}
