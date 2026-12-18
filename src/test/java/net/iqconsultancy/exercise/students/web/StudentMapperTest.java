package net.iqconsultancy.exercise.students.web;

import net.iqconsultancy.exercise.students.domain.StudentStatusEnum;
import net.iqconsultancy.exercise.students.web.dto.CreateStudentRequest;
import net.iqconsultancy.exercise.students.web.dto.PostalAddressRequest;
import net.iqconsultancy.exercise.students.web.dto.PostalAddressResponse;
import net.iqconsultancy.exercise.students.web.dto.StudentNoteResponse;
import org.junit.jupiter.api.Test;

import static net.iqconsultancy.exercise.students.StudentFixtures.*;
import static org.assertj.core.api.Assertions.assertThat;

class StudentMapperTest {
    @Test
    void mapsRequestToTypedCommand() {
        var command = StudentMapper.toCommand(request());
        assertThat(command).isEqualTo(command());
    }

    @Test
    void mapsOptionalFieldsToNull() {
        var dto = new CreateStudentRequest("STU-001", "Anna", "Muster", "anna@example.com", null,
                null, new PostalAddressRequest("Hauptstraße", null, "1010", "Vienna", "AT"), null, REGISTRATION_DATE);
        var command = StudentMapper.toCommand(dto);
        assertThat(command.company()).isNull();
        assertThat(command.phone()).isNull();
        assertThat(command.correspondenceAddress()).isNull();
        assertThat(command.homeAddress().houseNumber()).isNull();

        var response = StudentMapper.toResponse(command.toStudent());
        assertThat(response.company()).isNull();
        assertThat(response.phone()).isNull();
        assertThat(response.correspondenceAddress()).isNull();
        assertThat(response.homeAddress().houseNumber()).isNull();
        assertThat(response.notes()).isEmpty();
    }

    @Test
    void mapsAllStudentDataToResponseWithoutExposingWrapperObjects() {
        var student = student();
        var note = note();
        student.addNote(note);
        var response = StudentMapper.toResponse(student);
        assertThat(response.id()).isEqualTo(student.getId().value().toString());
        assertThat(response.ref()).isEqualTo(REF.value());
        assertThat(response.firstName()).isEqualTo(FIRST.value());
        assertThat(response.lastName()).isEqualTo(LAST.value());
        assertThat(response.email()).isEqualTo(EMAIL.value());
        assertThat(response.company()).isEqualTo(COMPANY.value());
        assertThat(response.phone()).isEqualTo(PHONE.value());
        assertThat(response.homeAddress()).isEqualTo(new PostalAddressResponse("Hauptstraße", "12A", "1010", "Vienna", "AT"));
        assertThat(response.correspondenceAddress()).isEqualTo(new PostalAddressResponse("Nebenstraße", null, "1020", "Vienna", "AT"));
        assertThat(response.registeredOn()).isEqualTo(REGISTRATION_DATE);
        assertThat(response.status()).isEqualTo(StudentStatusEnum.ACTIVE);
        assertThat(response.active()).isTrue();
        assertThat(response.notes()).containsExactly(new StudentNoteResponse(note.id().value().toString(),
                note.kind(), note.text().value(), note.recordedAt()));
    }
}
