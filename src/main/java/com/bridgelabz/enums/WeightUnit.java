package com.bridgelabz.enums;

import com.bridgelabz.interfaces.IMeasurable;

public enum WeightUnit implements IMeasurable {
    KG(1000), GRAM(1);

    private final double baseFactor;

    WeightUnit(double baseFactor) {
        this.baseFactor = baseFactor;
    }

    public String getUnitName() { return name(); }
    public String getMeasurementType() { return "Weight"; }

    public double toBaseUnit(double value) {
        return value * baseFactor;
    }
}