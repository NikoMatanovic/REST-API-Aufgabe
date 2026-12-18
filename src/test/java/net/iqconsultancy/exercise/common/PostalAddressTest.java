package net.iqconsultancy.exercise.common;

import net.iqconsultancy.exercise.common.valueobjects.*;
import org.junit.jupiter.api.Test;

import static net.iqconsultancy.exercise.students.StudentFixtures.*;
import static org.assertj.core.api.Assertions.*;

class PostalAddressTest {
    @Test
    void createsAddressAndOptionalHouseNumber() {
        assertThat(HOME.street().value()).isEqualTo("Hauptstraße");
        assertThat(HOME.houseNumber().value()).isEqualTo("12A");
        assertThat(HOME.postalCode().value()).isEqualTo("1010");
        assertThat(HOME.city().value()).isEqualTo("Vienna");
        assertThat(HOME.countryCode().value()).isEqualTo("AT");
        assertThat(CORRESPONDENCE.houseNumber()).isNull();
        assertThat(new PostalAddress(HOME.street(), HOME.houseNumber(), HOME.postalCode(),
                HOME.city(), HOME.countryCode())).isEqualTo(HOME);
    }

    @Test
    void rejectsMissingMandatoryParts() {
        assertThatIllegalArgumentException().isThrownBy(() -> new PostalAddress(null, HOME.houseNumber(), HOME.postalCode(), HOME.city(), HOME.countryCode()));
        assertThatIllegalArgumentException().isThrownBy(() -> new PostalAddress(HOME.street(), null, null, HOME.city(), HOME.countryCode()));
        assertThatIllegalArgumentException().isThrownBy(() -> new PostalAddress(HOME.street(), null, HOME.postalCode(), null, HOME.countryCode()));
        assertThatIllegalArgumentException().isThrownBy(() -> new PostalAddress(HOME.street(), null, HOME.postalCode(), HOME.city(), null));
    }
}
