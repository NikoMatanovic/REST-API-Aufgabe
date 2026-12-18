package net.iqconsultancy.exercise.common.valueobjects;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record CityName(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 120;

    public CityName {
        Guard.text(value, MAX_LENGTH, "City name");
    }
}
