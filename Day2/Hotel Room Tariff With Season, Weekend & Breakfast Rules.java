/*
At LakeView Resort, room types charge nightly 
base baseRates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. 
Peak-season bookings add 25% onto base, 
weekend nights add Rs 500 per night, 
optional breakfast adds Rs 350 per night.

Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
1. Base & Season: Apply 25% peak uplift directly onto the base nightly baseRate.
2. Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.

Problem Requirement
Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.

Sample Input
Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
Sample Output
Nightly baseRate : Rs 5850.00
3-Night Total: Rs 17550.00
*/


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double baseRate = 0;

        if (room == 'S') baseRate = 2500;
        else if (room == 'D') baseRate = 4000;
        else if (room == 'U') baseRate = 7000;

        if (peak.equalsIgnoreCase("Yes"))
        baseRate = baseRate + baseRate * 0.25;

        if (weekend.equalsIgnoreCase("Yes")) {
            baseRate = Nights > 1 ? baseRate + 500 : baseRate + 1000;
        }
        
        if (breakfast.equalsIgnoreCase("Yes"))
        baseRate += 350;

        double total = baseRate * nights;

        System.out.printf("Nightly baseRate : Rs %.2f%n", baseRate);
        System.out.printf("%d-Night Total: Rs %.2f", nights, total);
    }
}