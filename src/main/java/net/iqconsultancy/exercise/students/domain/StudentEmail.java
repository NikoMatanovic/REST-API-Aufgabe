package net.iqconsultancy.exercise.students.domain;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record StudentEmail(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 160;
    public static final String FORMAT = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";

    public StudentEmail {
        Guard.text(value, MAX_LENGTH, "Email");
        if (!value.matches(FORMAT)) {
            throw new IllegalArgumentException("Email must be a valid email address");
        }
    }
}
