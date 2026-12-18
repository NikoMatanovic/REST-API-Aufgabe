package net.iqconsultancy.exercise.students.web.dto;

import net.iqconsultancy.exercise.students.domain.StudentStatusEnum;

import java.time.LocalDate;
import java.util.List;

public record StudentResponse(
        String id,
        String ref,
        String firstName,
        String lastName,
        String email,
        String company,
        String phone,
        PostalAddressResponse homeAddress,
        PostalAddressResponse correspondenceAddress,
        LocalDate registeredOn,
        StudentStatusEnum status,
        boolean active,
        List<StudentNoteResponse> notes
) {}
