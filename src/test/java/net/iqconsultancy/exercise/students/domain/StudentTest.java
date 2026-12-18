package net.iqconsultancy.exercise.students.domain;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static net.iqconsultancy.exercise.students.StudentFixtures.*;
import static org.assertj.core.api.Assertions.*;

class StudentTest {
    @Test
    void createsStudentWithDefaultStatusAndNoNotes() {
        Student student = student();
        assertThat(student.getId()).isNotNull().isNotEqualTo(student().getId());
        assertThat(student.getRef()).isEqualTo(REF);
        assertThat(student.getFirstName()).isEqualTo(FIRST);
        assertThat(student.getLastName()).isEqualTo(LAST);
        assertThat(student.getEmail()).isEqualTo(EMAIL);
        assertThat(student.getCompany()).isEqualTo(COMPANY);
        assertThat(student.getPhone()).isEqualTo(PHONE);
        assertThat(student.getHomeAddress()).isEqualTo(HOME);
        assertThat(student.getCorrespondenceAddress()).isEqualTo(CORRESPONDENCE);
        assertThat(student.getRegisteredOn()).isEqualTo(REGISTRATION_DATE);
        assertThat(student.getStatus()).isEqualTo(StudentStatusEnum.ACTIVE);
        assertThat(student.isActive()).isTrue();
        assertThat(student.getNotes()).isEmpty();
    }

    @Test
    void optionalFieldsCanBeAbsent() {
        Student student = Student.create(REF, FIRST, LAST, EMAIL, null, null, HOME, null, REGISTRATION_DATE);
        assertThat(student.getCompany()).isNull();
        assertThat(student.getPhone()).isNull();
        assertThat(student.getCorrespondenceAddress()).isNull();
    }

    @Test
    void mandatoryFieldsCannotBeNull() {
        assertThatIllegalArgumentException().isThrownBy(() -> Student.create(null, FIRST, LAST, EMAIL, COMPANY, PHONE, HOME, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> Student.create(REF, null, LAST, EMAIL, COMPANY, PHONE, HOME, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> Student.create(REF, FIRST, null, EMAIL, COMPANY, PHONE, HOME, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> Student.create(REF, FIRST, LAST, null, COMPANY, PHONE, HOME, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> Student.create(REF, FIRST, LAST, EMAIL, COMPANY, PHONE, null, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> Student.create(REF, FIRST, LAST, EMAIL, COMPANY, PHONE, HOME, null, null));
    }

    @Test
    void restoresExistingStatusAndPreservesOrderedNotes() {
        StudentId id = StudentId.generate();
        StudentNote first = note();
        List<StudentNote> notes = new ArrayList<>(List.of(first));
        Student student = Student.restore(id, REF, FIRST, LAST, EMAIL, COMPANY, PHONE, HOME,
                CORRESPONDENCE, REGISTRATION_DATE, StudentStatusEnum.BLOCKED, false, notes);
        notes.clear();
        StudentNote second = note();
        student.addNote(second);
        assertThat(student.getId()).isEqualTo(id);
        assertThat(student.getStatus()).isEqualTo(StudentStatusEnum.BLOCKED);
        assertThat(student.isActive()).isFalse();
        assertThat(student.getNotes()).containsExactly(first, second);
        assertThatExceptionOfType(UnsupportedOperationException.class).isThrownBy(() -> student.getNotes().clear());
        assertThatIllegalArgumentException().isThrownBy(() -> student.addNote(null));
    }

    @Test
    void restoreRejectsMissingIdStatusOrNotes() {
        StudentId id = StudentId.generate();
        assertThatIllegalArgumentException().isThrownBy(() -> Student.restore(null, REF, FIRST, LAST, EMAIL, null, null, HOME, null, REGISTRATION_DATE, StudentStatusEnum.ACTIVE, true, List.of()));
        assertThatIllegalArgumentException().isThrownBy(() -> Student.restore(id, REF, FIRST, LAST, EMAIL, null, null, HOME, null, REGISTRATION_DATE, null, true, List.of()));
        assertThatIllegalArgumentException().isThrownBy(() -> Student.restore(id, REF, FIRST, LAST, EMAIL, null, null, HOME, null, REGISTRATION_DATE, StudentStatusEnum.ACTIVE, true, null));
    }
}
