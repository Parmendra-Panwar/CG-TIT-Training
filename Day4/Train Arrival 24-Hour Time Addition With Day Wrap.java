/*
Train Arrival 24-Hour Time Addition With Day Wrap
Scenario
Station announcer Meera adds a train's travel duration (in minutes) 
onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
1. Convert to Total Minutes: (hour * 60 + minute) + duration.
2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.

Problem Requirement
Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.

Sample Input
Departure: 22:45 | Travel Duration: 195 minutes
Sample Output
Arrival Time: 02:00 (+1 day)
*/


public class Main {
    public static void main(String[] args) {
        int hour = 22, minute = 45, duration = 195;

        int total = hour * 60 + minute + duration;
        int days = total / 1440;
        total %= 1440;

        hour = total / 60;
        minute = total % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n", hour, minute, days);
    }
}