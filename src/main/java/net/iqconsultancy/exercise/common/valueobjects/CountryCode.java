package net.iqconsultancy.exercise.common.valueobjects;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record CountryCode(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 2;

    public CountryCode {
        Guard.text(value, MAX_LENGTH, "Country code");
        if (!value.matches("[A-Z]{2}")) {
            throw new IllegalArgumentException("Country code must consist of two uppercase letters");
        }
    }
}
