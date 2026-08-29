package org.example;

public class Converter {

    private static final int OUNCES_PER_POUND = 16;

    public String toPounds(int ounces) {
        double pounds = (double) ounces / OUNCES_PER_POUND;
        String units = "lbs";
        if (pounds == 1.0) {
            units = "lb";
        }
        return String.format("%.4f %s", pounds, units);
    }

    public String toPoundsAndOunces(int ounces) {
        int pounds = ounces / OUNCES_PER_POUND;
        int extraOunces = ounces % OUNCES_PER_POUND;
        String units = "lbs";
        if (pounds == 1) {
            units = "lb";
        }
        return String.format("%d %s %d oz", pounds, units, extraOunces);
    }

    public String toOunces(int pounds, int ounces) {
        int totalOunces = pounds * OUNCES_PER_POUND + ounces;
        return String.format("%d oz", totalOunces);
    }
}
