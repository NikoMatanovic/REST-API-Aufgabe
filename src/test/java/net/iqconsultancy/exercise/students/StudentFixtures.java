package net.iqconsultancy.exercise.students;

import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.common.valueobjects.*;
import net.iqconsultancy.exercise.students.domain.*;
import net.iqconsultancy.exercise.students.service.CreateStudentCommand;
import net.iqconsultancy.exercise.students.web.dto.CreateStudentRequest;
import net.iqconsultancy.exercise.students.web.dto.PostalAddressRequest;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class StudentFixtures {
    private StudentFixtures() {}

    public static final StudentRef REF = new StudentRef("STU-001");
    public static final StudentFirstName FIRST = new StudentFirstName("Anna");
    public static final StudentLastName LAST = new StudentLastName("Muster");
    public static final StudentEmail EMAIL = new StudentEmail("anna@example.com");
    public static final CompanyName COMPANY = new CompanyName("Example GmbH");
    public static final StudentPhone PHONE = new StudentPhone("+43 1234567");
    public static final LocalDate REGISTRATION_DATE = LocalDate.of(2026, 9, 1);
    public static final PostalAddress HOME = new PostalAddress(
            new StreetName("Hauptstraße"), new HouseNumber("12A"), new PostalCode("1010"),
            new CityName("Vienna"), new CountryCode("AT"));
    public static final PostalAddress CORRESPONDENCE = new PostalAddress(
            new StreetName("Nebenstraße"), null, new PostalCode("1020"),
            new CityName("Vienna"), new CountryCode("AT"));

    public static Student student() {
        return command().toStudent();
    }

    public static CreateStudentCommand command() {
        return command(REF.value(), EMAIL.value());
    }

    public static CreateStudentCommand command(String ref, String email) {
        return new CreateStudentCommand(new StudentRef(ref), FIRST, LAST, new StudentEmail(email),
                COMPANY, PHONE, HOME, CORRESPONDENCE, REGISTRATION_DATE);
    }

    public static PostalAddressRequest addressRequest() {
        return new PostalAddressRequest("Hauptstraße", "12A", "1010", "Vienna", "AT");
    }

    public static CreateStudentRequest request() {
        return new CreateStudentRequest(REF.value(), FIRST.value(), LAST.value(), EMAIL.value(),
                COMPANY.value(), PHONE.value(), addressRequest(),
                new PostalAddressRequest("Nebenstraße", null, "1020", "Vienna", "AT"), REGISTRATION_DATE);
    }

    public static StudentNote note() {
        return StudentNote.create(StudentNoteKindEnum.PRAISE, new NoteText("Excellent work"),
                LocalDateTime.of(2026, 10, 1, 10, 30));
    }
}
