package com.bridgelabz.enums;

import com.bridgelabz.interfaces.IMeasurable;

public enum LengthUnit implements IMeasurable {
    FEET(12), INCH(1);

    private final double baseFactor;

    LengthUnit(double baseFactor) {
        this.baseFactor = baseFactor;
    }

    public String getUnitName() {
        return name();
    }

    public String getMeasurementType() {
        return "Length";
    }

    public double toBaseUnit(double value) {
        return value * baseFactor;
    }
}