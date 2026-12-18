package net.iqconsultancy.exercise.students.service;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.students.domain.Student;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Temporary implementation of the port. No database or JPA is required by T1.
 * Students exist only until the application is restarted.
 */
@Service
public class InMemoryStudentService implements StudentPort {
    private final Map<StudentRef, Student> students = new LinkedHashMap<>();

    @Override
    public synchronized List<Student> findAll() {
        return List.copyOf(students.values());
    }

    @Override
    public synchronized Optional<Student> findByRef(StudentRef ref) {
        Guard.required(ref, "Student ref");
        return Optional.ofNullable(students.get(ref));
    }

    @Override
    public synchronized Student create(CreateStudentCommand command) {
        Guard.required(command, "Create student command");
        if (students.containsKey(command.ref())) {
            throw new DuplicateStudentException("Student ref already exists");
        }
        boolean emailExists = students.values().stream()
                .anyMatch(s -> s.getEmail().value().equalsIgnoreCase(command.email().value()));
        if (emailExists) {
            throw new DuplicateStudentException("Student email already exists");
        }

        Student student = command.toStudent();
        students.put(student.getRef(), student);
        return student;
    }
}
