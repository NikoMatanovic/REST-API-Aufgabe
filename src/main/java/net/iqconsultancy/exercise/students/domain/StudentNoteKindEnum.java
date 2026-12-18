package net.iqconsultancy.exercise.students.domain;

import net.iqconsultancy.exercise.common.CodedEnum;

public enum StudentNoteKindEnum implements CodedEnum {
    REMARK("RE"),
    COMPLAINT("CO"),
    PRAISE("PR"),
    RESTRICTION("RI");

    private final String code;

    StudentNoteKindEnum(String code) {
        this.code = code;
    }

    @Override
    public String code() {
        return code;
    }
}
