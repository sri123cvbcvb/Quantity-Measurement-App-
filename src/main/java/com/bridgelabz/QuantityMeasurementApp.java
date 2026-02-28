package com.bridgelabz;

public class QuantityMeasurementApp {

    // Inner class representing Feet measurement
    public static class Feet {

        private final double value;

        // Constructor
        public Feet(double value) {
            this.value = value;
        }

        // Override equals method
        @Override
        public boolean equals(Object obj) {

            // 1. Same reference check
            if (this == obj) {
                return true;
            }

            // 2. Null check
            if (obj == null) {
                return false;
            }

            // 3. Type check
            if (this.getClass() != obj.getClass()) {
                return false;
            }

            // 4. Safe casting
            Feet other = (Feet) obj;

            // 5. Compare values using Double.compare
            return Double.compare(this.value, other.value) == 0;
        }

        // Best practice: override hashCode when overriding equals
        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }
    }

    // Main method to test manually
    public static void main(String[] args) {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Equal: " + feet1.equals(feet2));
    }
}