package com.bridgelabz.enums;

import com.bridgelabz.interfaces.IMeasurable;

public enum TemperatureUnit implements IMeasurable {
    CELSIUS, FAHRENHEIT;

    public String getUnitName() { return name(); }
    public String getMeasurementType() { return "Temperature"; }

    public double toBaseUnit(double value) {
        if (this == CELSIUS) return value;
        return (value - 32) * 5 / 9;
    }
}