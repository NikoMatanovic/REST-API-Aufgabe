package net.iqconsultancy.exercise.students.domain;

import net.iqconsultancy.exercise.common.CodedEnum;

public enum StudentStatusEnum implements CodedEnum {
    ACTIVE("A"),
    INACTIVE("I"),
    BLOCKED("B"),
    ARCHIVED("X");

    private final String code;

    StudentStatusEnum(String code) {
        this.code = code;
    }

    @Override
    public String code() {
        return code;
    }
}
