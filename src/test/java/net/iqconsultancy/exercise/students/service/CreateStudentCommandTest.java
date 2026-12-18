package net.iqconsultancy.exercise.students.service;

import org.junit.jupiter.api.Test;

import static net.iqconsultancy.exercise.students.StudentFixtures.*;
import static org.assertj.core.api.Assertions.*;

class CreateStudentCommandTest {
    @Test
    void convertsToStudent() {
        var command = command();
        var student = command.toStudent();
        assertThat(student.getRef()).isEqualTo(command.ref());
        assertThat(student.getFirstName()).isEqualTo(command.firstName());
        assertThat(student.getLastName()).isEqualTo(command.lastName());
        assertThat(student.getEmail()).isEqualTo(command.email());
        assertThat(student.getCompany()).isEqualTo(command.company());
        assertThat(student.getPhone()).isEqualTo(command.phone());
        assertThat(student.getHomeAddress()).isEqualTo(command.homeAddress());
        assertThat(student.getCorrespondenceAddress()).isEqualTo(command.correspondenceAddress());
        assertThat(student.getRegisteredOn()).isEqualTo(command.registeredOn());
    }

    @Test
    void rejectsMissingRequiredFields() {
        assertThatIllegalArgumentException().isThrownBy(() -> new CreateStudentCommand(null, FIRST, LAST, EMAIL, COMPANY, PHONE, HOME, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> new CreateStudentCommand(REF, null, LAST, EMAIL, COMPANY, PHONE, HOME, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> new CreateStudentCommand(REF, FIRST, null, EMAIL, COMPANY, PHONE, HOME, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> new CreateStudentCommand(REF, FIRST, LAST, null, COMPANY, PHONE, HOME, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> new CreateStudentCommand(REF, FIRST, LAST, EMAIL, COMPANY, PHONE, null, null, REGISTRATION_DATE));
        assertThatIllegalArgumentException().isThrownBy(() -> new CreateStudentCommand(REF, FIRST, LAST, EMAIL, COMPANY, PHONE, HOME, null, null));
    }
}
