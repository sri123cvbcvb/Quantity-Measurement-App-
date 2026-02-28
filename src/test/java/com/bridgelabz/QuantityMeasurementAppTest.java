package com.bridgelabz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.bridgelabz.QuantityMeasurementApp.Feet;

public class QuantityMeasurementAppTest {

    @Test
    void givenTwoFeetValues_whenSameValue_shouldReturnTrue() {
        Feet first = new Feet(1.0);
        Feet second = new Feet(1.0);

        assertTrue(first.equals(second));
    }

    @Test
    void givenTwoFeetValues_whenDifferentValue_shouldReturnFalse() {
        Feet first = new Feet(1.0);
        Feet second = new Feet(2.0);

        assertFalse(first.equals(second));
    }

    @Test
    void givenFeetValue_whenComparedWithNull_shouldReturnFalse() {
        Feet feet = new Feet(1.0);

        assertFalse(feet.equals(null));
    }

    @Test
    void givenFeetValue_whenComparedWithDifferentClass_shouldReturnFalse() {
        Feet feet = new Feet(1.0);
        String value = "1.0";

        assertFalse(feet.equals(value));
    }

    @Test
    void givenSameFeetReference_whenCompared_shouldReturnTrue() {
        Feet feet = new Feet(1.0);

        assertTrue(feet.equals(feet));
    }
}