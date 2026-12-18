package net.iqconsultancy.exercise.students.service;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.common.valueobjects.PostalAddress;
import net.iqconsultancy.exercise.students.domain.*;

import java.time.LocalDate;

/** Application-layer input. No HTTP, JSON or persistence dependencies. */
public record CreateStudentCommand(
        StudentRef ref,
        StudentFirstName firstName,
        StudentLastName lastName,
        StudentEmail email,
        CompanyName company,
        StudentPhone phone,
        PostalAddress homeAddress,
        PostalAddress correspondenceAddress,
        LocalDate registeredOn
) {
    public CreateStudentCommand {
        Guard.required(ref, "Student ref");
        Guard.required(firstName, "First name");
        Guard.required(lastName, "Last name");
        Guard.required(email, "Email");
        Guard.required(homeAddress, "Home address");
        Guard.required(registeredOn, "Registered on");
    }

    public Student toStudent() {
        return Student.create(ref, firstName, lastName, email, company, phone,
                homeAddress, correspondenceAddress, registeredOn);
    }
}
