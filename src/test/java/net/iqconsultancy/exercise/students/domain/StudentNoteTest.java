package net.iqconsultancy.exercise.students.domain;

import org.junit.jupiter.api.Test;

import static net.iqconsultancy.exercise.students.StudentFixtures.*;
import static org.assertj.core.api.Assertions.*;

class StudentNoteTest {
    @Test
    void creationAssignsIdAndKeepsNoteData() {
        StudentNote note = note();
        assertThat(note.id()).isNotNull().isNotEqualTo(note().id());
        assertThat(note.kind()).isEqualTo(StudentNoteKindEnum.PRAISE);
        assertThat(note.text().value()).isEqualTo("Excellent work");
        assertThat(note.recordedAt().toLocalDate()).isEqualTo(java.time.LocalDate.of(2026,10,1));
    }

    @Test
    void rejectsMissingMandatoryValues() {
        StudentNote n = note();
        assertThatIllegalArgumentException().isThrownBy(() -> new StudentNote(null, n.kind(), n.text(), n.recordedAt()));
        assertThatIllegalArgumentException().isThrownBy(() -> new StudentNote(n.id(), null, n.text(), n.recordedAt()));
        assertThatIllegalArgumentException().isThrownBy(() -> new StudentNote(n.id(), n.kind(), null, n.recordedAt()));
        assertThatIllegalArgumentException().isThrownBy(() -> new StudentNote(n.id(), n.kind(), n.text(), null));
    }
}
