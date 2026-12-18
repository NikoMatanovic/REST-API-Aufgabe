package net.iqconsultancy.exercise.students.service;

import net.iqconsultancy.exercise.common.refs.StudentRef;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static net.iqconsultancy.exercise.students.StudentFixtures.*;
import static org.assertj.core.api.Assertions.*;

class InMemoryStudentServiceTest {
    private StudentPort port;

    @BeforeEach
    void setUp() {
        port = new InMemoryStudentService();
    }

    @Test
    void initiallyEmptyAndUnknownRefNotFound() {
        assertThat(port.findAll()).isEmpty();
        assertThat(port.findByRef(REF)).isEmpty();
    }

    @Test
    void createStoresStudentAndFindReturnsByNaturalKey() {
        var student = port.create(command());
        assertThat(student.getId()).isNotNull();
        assertThat(student.getRef()).isEqualTo(REF);
        assertThat(port.findByRef(REF)).containsSame(student);
        assertThat(port.findByRef(new StudentRef("UNKNOWN"))).isEmpty();
    }

    @Test
    void findAllReturnsInsertionOrderAndReadOnlyList() {
        var first = port.create(command());
        var beforeSecond = port.findAll();
        var second = port.create(command("STU-002", "ben@example.com"));
        assertThat(beforeSecond).containsExactly(first);
        assertThat(port.findAll()).containsExactly(first, second);
        assertThatExceptionOfType(UnsupportedOperationException.class).isThrownBy(() -> port.findAll().clear());
    }

    @Test
    void duplicateNaturalKeyRejectedWithoutOverwriting() {
        var first = port.create(command());
        assertThatExceptionOfType(DuplicateStudentException.class)
                .isThrownBy(() -> port.create(command(REF.value(), "another@example.com")))
                .withMessage("Student ref already exists");
        assertThat(port.findAll()).containsExactly(first);
    }

    @Test
    void duplicateEmailRejectedCaseInsensitively() {
        var first = port.create(command());
        assertThatExceptionOfType(DuplicateStudentException.class)
                .isThrownBy(() -> port.create(command("STU-002", "ANNA@example.com")))
                .withMessage("Student email already exists");
        assertThat(port.findAll()).containsExactly(first);
    }

    @Test
    void rejectsNullCommandAndRef() {
        assertThatIllegalArgumentException().isThrownBy(() -> port.create(null));
        assertThatIllegalArgumentException().isThrownBy(() -> port.findByRef(null));
    }
}
