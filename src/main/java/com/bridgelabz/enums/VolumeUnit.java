package com.bridgelabz.enums;

import com.bridgelabz.interfaces.IMeasurable;

public enum VolumeUnit implements IMeasurable {
    LITER(1000), ML(1);

    private final double baseFactor;

    VolumeUnit(double baseFactor) {
        this.baseFactor = baseFactor;
    }

    public String getUnitName() { return name(); }
    public String getMeasurementType() { return "Volume"; }

    public double toBaseUnit(double value) {
        return value * baseFactor;
    }
}