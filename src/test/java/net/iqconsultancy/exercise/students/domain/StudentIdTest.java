package net.iqconsultancy.exercise.students.domain;

import io.hypersistence.tsid.TSID;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class StudentIdTest {
    @Test
    void studentIdGeneratesAndRoundTrips() {
        StudentId id = StudentId.generate();
        assertThat(id.value()).isNotNull();
        assertThat(id).isNotEqualTo(StudentId.generate());
        assertThat(StudentId.fromString(id.value().toString())).isEqualTo(id);
        assertThat(new StudentId(id.value())).isEqualTo(id);
    }

    @Test
    void noteIdGeneratesAndRoundTrips() {
        StudentNoteId id = StudentNoteId.generate();
        assertThat(id.value()).isNotNull();
        assertThat(id).isNotEqualTo(StudentNoteId.generate());
        assertThat(StudentNoteId.fromString(id.value().toString())).isEqualTo(id);
        assertThat(new StudentNoteId(id.value())).isEqualTo(id);
    }

    @Test
    void invalidIdsRejected() {
        assertThatIllegalArgumentException().isThrownBy(() -> new StudentId((TSID) null));
        assertThatIllegalArgumentException().isThrownBy(() -> new StudentNoteId((TSID) null));
        assertThatIllegalArgumentException().isThrownBy(() -> StudentId.fromString(null));
        assertThatIllegalArgumentException().isThrownBy(() -> StudentNoteId.fromString(null));
        assertThatIllegalArgumentException().isThrownBy(() -> StudentId.fromString("invalid"));
        assertThatIllegalArgumentException().isThrownBy(() -> StudentNoteId.fromString("invalid"));
    }
}
