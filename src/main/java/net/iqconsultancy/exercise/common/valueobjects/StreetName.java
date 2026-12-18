package net.iqconsultancy.exercise.common.valueobjects;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record StreetName(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 120;

    public StreetName {
        Guard.text(value, MAX_LENGTH, "Street name");
    }
}
