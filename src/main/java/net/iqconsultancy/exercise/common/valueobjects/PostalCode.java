package net.iqconsultancy.exercise.common.valueobjects;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record PostalCode(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 10;

    public PostalCode {
        Guard.text(value, MAX_LENGTH, "Postal code");
    }
}
