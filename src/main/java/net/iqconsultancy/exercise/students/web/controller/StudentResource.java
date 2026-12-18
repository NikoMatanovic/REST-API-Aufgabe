package net.iqconsultancy.exercise.students.web.controller;

import net.iqconsultancy.exercise.students.domain.Student;
import net.iqconsultancy.exercise.students.service.StudentPort;
import net.iqconsultancy.exercise.students.web.StudentMapper;
import net.iqconsultancy.exercise.students.web.dto.StudentResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentResource {

    private final StudentPort studentPort;

    public StudentResource(StudentPort studentPort) {
        this.studentPort = studentPort;
    }

    @GetMapping
    public ResponseEntity<List<StudentResponse>> findAll() {
        List<Student> students = studentPort.findAll();

        List<StudentResponse> response = students.stream()
                .map(StudentMapper::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }
}