package net.iqconsultancy.exercise.students.domain;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record StudentFirstName(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 60;

    public StudentFirstName {
        Guard.text(value, MAX_LENGTH, "First name");
    }
}
