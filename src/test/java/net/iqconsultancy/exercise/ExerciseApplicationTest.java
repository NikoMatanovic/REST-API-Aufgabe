package net.iqconsultancy.exercise;

import net.iqconsultancy.exercise.students.service.InMemoryStudentService;
import net.iqconsultancy.exercise.students.service.StudentPort;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE, useMainMethod = SpringBootTest.UseMainMethod.ALWAYS)
class ExerciseApplicationTest {
    @Autowired
    private StudentPort studentPort;

    @Test
    void applicationContextProvidesStudentPort() {
        assertThat(studentPort).isInstanceOf(InMemoryStudentService.class);
    }
}
