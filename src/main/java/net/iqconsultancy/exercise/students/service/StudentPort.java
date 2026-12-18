package net.iqconsultancy.exercise.students.service;

import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.students.domain.Student;

import java.util.List;
import java.util.Optional;

public interface StudentPort {
    List<Student> findAll();
    Optional<Student> findByRef(StudentRef ref);
    Student create(CreateStudentCommand command);
}
