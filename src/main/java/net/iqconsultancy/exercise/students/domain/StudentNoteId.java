package net.iqconsultancy.exercise.students.domain;

import io.hypersistence.tsid.TSID;
import net.iqconsultancy.exercise.common.EntityId;
import net.iqconsultancy.exercise.common.Guard;

public record StudentNoteId(TSID value) implements EntityId {
    public StudentNoteId {
        Guard.required(value, "StudentNoteId");
    }

    public static StudentNoteId generate() {
        return new StudentNoteId(TSID.Factory.getTsid());
    }

    public static StudentNoteId fromString(String value) {
        return new StudentNoteId(TSID.from(Guard.required(value, "StudentNoteId")));
    }
}
