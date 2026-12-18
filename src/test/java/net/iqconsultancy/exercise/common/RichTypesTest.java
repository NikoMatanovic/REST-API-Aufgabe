package net.iqconsultancy.exercise.common;

import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.common.valueobjects.*;
import net.iqconsultancy.exercise.students.domain.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.function.Function;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

class RichTypesTest {
    static Stream<Arguments> stringTypes() {
        return Stream.of(
                rich("StudentRef", StudentRef::new, 14),
                rich("StreetName", StreetName::new, 120),
                rich("HouseNumber", HouseNumber::new, 16),
                rich("PostalCode", PostalCode::new, 10),
                rich("CityName", CityName::new, 120),
                rich("StudentFirstName", StudentFirstName::new, 60),
                rich("StudentLastName", StudentLastName::new, 60),
                rich("CompanyName", CompanyName::new, 120),
                rich("StudentPhone", StudentPhone::new, 20),
                rich("NoteText", NoteText::new, 1000)
        );
    }

    private static Arguments rich(String name, Function<String, SingleValue<String>> factory, int max) {
        return Arguments.of(name, factory, max);
    }

    @ParameterizedTest(name = "{0} accepts exact maximum length")
    @MethodSource("stringTypes")
    void acceptsValidText(String name, Function<String, SingleValue<String>> factory, int max) {
        assertThat(factory.apply("x".repeat(max)).value()).isEqualTo("x".repeat(max));
        assertThat(factory.apply("x")).isEqualTo(factory.apply("x"));
    }

    @ParameterizedTest(name = "{0} rejects missing, blank or oversized text")
    @MethodSource("stringTypes")
    void rejectsInvalidText(String name, Function<String, SingleValue<String>> factory, int max) {
        assertThatIllegalArgumentException().isThrownBy(() -> factory.apply(null));
        assertThatIllegalArgumentException().isThrownBy(() -> factory.apply(""));
        assertThatIllegalArgumentException().isThrownBy(() -> factory.apply(" 	"));
        assertThatIllegalArgumentException().isThrownBy(() -> factory.apply("x".repeat(max + 1)));
    }

    @Test
    void countryCodeAcceptsTwoUppercaseLetters() {
        assertThat(new CountryCode("AT").value()).isEqualTo("AT");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "A", "at", "12", "AUT"})
    void countryCodeRejectsInvalidInput(String input) {
        assertThatIllegalArgumentException().isThrownBy(() -> new CountryCode(input));
    }

    @Test
    void emailAcceptsValidAndMaximumLength() {
        assertThat(new StudentEmail("a@example.com").value()).isEqualTo("a@example.com");
        String email = "a".repeat(148) + "@example.com";
        assertThat(email).hasSize(160);
        assertThat(new StudentEmail(email).value()).isEqualTo(email);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "no-at", "a@", "a@b", "a b@example.com", "a@@example.com"})
    void emailRejectsInvalidInput(String input) {
        assertThatIllegalArgumentException().isThrownBy(() -> new StudentEmail(input));
    }

    @Test
    void oversizedEmailRejected() {
        assertThatIllegalArgumentException().isThrownBy(() -> new StudentEmail("a".repeat(149) + "@example.com"));
    }
}
