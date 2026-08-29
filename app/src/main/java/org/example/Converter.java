package org.example;

public class Converter {

    private static final int OUNCES_PER_POUND = 16;

    public String toPounds(int ounces) {
        double pounds = (double) ounces / OUNCES_PER_POUND;
        return String.format("%.4f lbs", pounds);
    }

    public String toPoundsAndOunces(int ounces) {
        int pounds = ounces / OUNCES_PER_POUND;
        int extraOunces = ounces % OUNCES_PER_POUND;
        return String.format("%d lbs %d oz", pounds, extraOunces);
    }
}
