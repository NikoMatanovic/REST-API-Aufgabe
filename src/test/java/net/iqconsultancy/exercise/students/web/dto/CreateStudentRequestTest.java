package net.iqconsultancy.exercise.students.web.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.stream.Collectors;

import static net.iqconsultancy.exercise.students.StudentFixtures.*;
import static org.assertj.core.api.Assertions.assertThat;

class CreateStudentRequestTest {
    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    private static Set<String> violations(Object dto) {
        return validator.validate(dto).stream()
                .map(ConstraintViolation::getPropertyPath)
                .map(Object::toString)
                .collect(Collectors.toSet());
    }

    @Test
    void fullRequestIsValid() {
        assertThat(violations(request())).isEmpty();
    }

    @Test
    void optionalContactFieldsMayBeNull() {
        var dto = new CreateStudentRequest("STU-001", "Anna", "Muster", "anna@example.com",
                null, null, new PostalAddressRequest("Main Street", null, "1010", "Vienna", "AT"),
                null, REGISTRATION_DATE);
        assertThat(violations(dto)).isEmpty();
    }

    @Test
    void requiredFieldsCannotBeMissing() {
        var dto = new CreateStudentRequest(null, null, null, null, null, null, null, null, null);
        assertThat(violations(dto)).containsExactlyInAnyOrder(
                "ref", "firstName", "lastName", "email", "homeAddress", "registeredOn");
    }

    @Test
    void requiredTextCannotBeBlank() {
        var dto = new CreateStudentRequest(" ", "", "  ", " ", null, null, addressRequest(), null, REGISTRATION_DATE);
        assertThat(violations(dto)).containsExactlyInAnyOrder("ref", "firstName", "lastName", "email");
    }

    @Test
    void oversizedStringsRejected() {
        var dto = new CreateStudentRequest("x".repeat(15), "x".repeat(61), "x".repeat(61),
                "a".repeat(149) + "@example.com", "x".repeat(121), "x".repeat(21),
                addressRequest(), null, REGISTRATION_DATE);
        assertThat(violations(dto)).containsExactlyInAnyOrder(
                "ref", "firstName", "lastName", "email", "company", "phone");
    }

    @Test
    void invalidEmailAndBlankOptionalStringsRejected() {
        var dto = new CreateStudentRequest("STU-001", "Anna", "Muster", "not-an-email",
                "", " ", addressRequest(), null, REGISTRATION_DATE);
        assertThat(violations(dto)).containsExactlyInAnyOrder("email", "company", "phone");
    }

    @Test
    void nestedAddressesAreValidatedViaValid() {
        var invalid = new PostalAddressRequest(" ", " ".repeat(17), "x".repeat(11), null, "at");
        var dto = new CreateStudentRequest("STU-001", "Anna", "Muster", "anna@example.com",
                null, null, invalid, invalid, REGISTRATION_DATE);
        assertThat(violations(dto)).containsExactlyInAnyOrder(
                "homeAddress.street", "homeAddress.houseNumber", "homeAddress.postalCode",
                "homeAddress.city", "homeAddress.countryCode",
                "correspondenceAddress.street", "correspondenceAddress.houseNumber",
                "correspondenceAddress.postalCode", "correspondenceAddress.city",
                "correspondenceAddress.countryCode");
    }

    @Test
    void addressMaximumLengthsAndMissingRequiredParts() {
        assertThat(violations(new PostalAddressRequest(
                "x".repeat(120), "x".repeat(16), "x".repeat(10), "x".repeat(120), "AT"))).isEmpty();
        assertThat(violations(new PostalAddressRequest(
                "x".repeat(121), null, null, "x".repeat(121), null)))
                .containsExactlyInAnyOrder("street", "postalCode", "city", "countryCode");
    }
}
