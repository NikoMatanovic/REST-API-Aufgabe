package net.iqconsultancy.exercise.students.domain;

import io.hypersistence.tsid.TSID;
import net.iqconsultancy.exercise.common.EntityId;
import net.iqconsultancy.exercise.common.Guard;

public record StudentId(TSID value) implements EntityId {
    public StudentId {
        Guard.required(value, "StudentId");
    }

    public static StudentId generate() {
        return new StudentId(TSID.Factory.getTsid());
    }

    public static StudentId fromString(String value) {
        return new StudentId(TSID.from(Guard.required(value, "StudentId")));
    }
}
