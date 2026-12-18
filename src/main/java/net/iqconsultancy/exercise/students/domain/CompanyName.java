package net.iqconsultancy.exercise.students.domain;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record CompanyName(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 120;

    public CompanyName {
        Guard.text(value, MAX_LENGTH, "Company name");
    }
}
