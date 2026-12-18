package net.iqconsultancy.exercise.students.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StudentEnumsTest {
    @Test
    void statusCodesMatchModel() {
        assertThat(StudentStatusEnum.values()).extracting(StudentStatusEnum::code)
                .containsExactly("A", "I", "B", "X");
        assertThat(StudentStatusEnum.valueOf("ACTIVE").code()).isEqualTo("A");
    }

    @Test
    void noteCodesMatchModel() {
        assertThat(StudentNoteKindEnum.values()).extracting(StudentNoteKindEnum::code)
                .containsExactly("RE", "CO", "PR", "RI");
        assertThat(StudentNoteKindEnum.valueOf("PRAISE").code()).isEqualTo("PR");
    }
}
