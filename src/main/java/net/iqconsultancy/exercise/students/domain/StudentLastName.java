package net.iqconsultancy.exercise.students.domain;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record StudentLastName(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 60;

    public StudentLastName {
        Guard.text(value, MAX_LENGTH, "Last name");
    }
}
