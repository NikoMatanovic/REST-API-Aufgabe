package net.iqconsultancy.exercise.students.web.dto;

import net.iqconsultancy.exercise.students.domain.StudentNoteKindEnum;
import java.time.LocalDateTime;

public record StudentNoteResponse(String id, StudentNoteKindEnum kind, String text, LocalDateTime recordedAt) {}
