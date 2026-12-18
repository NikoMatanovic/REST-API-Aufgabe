package net.iqconsultancy.exercise.students.web.dto;

import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.students.domain.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/** JSON command DTO: annotate the controller parameter with @Valid. */
public record CreateStudentRequest(
        @NotBlank @Size(max = StudentRef.MAX_LENGTH) String ref,
        @NotBlank @Size(max = StudentFirstName.MAX_LENGTH) String firstName,
        @NotBlank @Size(max = StudentLastName.MAX_LENGTH) String lastName,
        @NotBlank @Email @Pattern(regexp = StudentEmail.FORMAT) @Size(max = StudentEmail.MAX_LENGTH) String email,
        @Size(max = CompanyName.MAX_LENGTH) @Pattern(regexp = "(?s).*\\S.*") String company,
        @Size(max = StudentPhone.MAX_LENGTH) @Pattern(regexp = "(?s).*\\S.*") String phone,
        @NotNull @Valid PostalAddressRequest homeAddress,
        @Valid PostalAddressRequest correspondenceAddress,
        @NotNull LocalDate registeredOn
) {}
