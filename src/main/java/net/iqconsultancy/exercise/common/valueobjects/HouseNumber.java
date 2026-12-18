package net.iqconsultancy.exercise.common.valueobjects;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record HouseNumber(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 16;

    public HouseNumber {
        Guard.text(value, MAX_LENGTH, "House number");
    }
}
