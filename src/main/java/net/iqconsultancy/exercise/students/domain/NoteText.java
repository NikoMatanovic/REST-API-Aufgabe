package net.iqconsultancy.exercise.students.domain;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.SingleValue;

public record NoteText(String value) implements SingleValue<String> {
    public static final int MAX_LENGTH = 1000;

    public NoteText {
        Guard.text(value, MAX_LENGTH, "Note text");
    }
}
