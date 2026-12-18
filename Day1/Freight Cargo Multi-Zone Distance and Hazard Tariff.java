/*
At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.
Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
1. Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
2. Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
3. Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
Problem Requirement
Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.

Sample Input
Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
Sample Output
Zone Base Charge  : Rs 1080.00
Heavy Fee (10%)   : Rs 108.00
Hazard Escort Fee : Rs 500.00
Priority Total    : Rs 2110.00
 */

public class Main {
    public static void main(String[] args) {
        char zone = 'E';
        double weight = 60;
        boolean hazardous = true, priority = true;

        double rate = 0;

        switch (zone) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
        }

        double base = weight * rate;
        double heavyFee = (weight > 50) ? base * 0.10 : 0;
        double hazardFee = hazardous ? 500 : 0;

        double total = base + heavyFee + hazardFee;

        if (priority)
            total *= 1.25;

        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}