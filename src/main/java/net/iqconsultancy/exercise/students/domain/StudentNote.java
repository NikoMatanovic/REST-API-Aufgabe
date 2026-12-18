package net.iqconsultancy.exercise.students.domain;

import net.iqconsultancy.exercise.common.Guard;

import java.time.LocalDateTime;

public record StudentNote(
        StudentNoteId id,
        StudentNoteKindEnum kind,
        NoteText text,
        LocalDateTime recordedAt
) {
    public StudentNote {
        Guard.required(id, "Note id");
        Guard.required(kind, "Note kind");
        Guard.required(text, "Note text");
        Guard.required(recordedAt, "Recorded at");
    }

    public static StudentNote create(StudentNoteKindEnum kind, NoteText text, LocalDateTime recordedAt) {
        return new StudentNote(StudentNoteId.generate(), kind, text, recordedAt);
    }
}
