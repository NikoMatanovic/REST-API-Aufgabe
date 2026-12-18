package net.iqconsultancy.exercise.students.domain;

import net.iqconsultancy.exercise.common.Guard;
import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.common.valueobjects.PostalAddress;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Non-JPA aggregate root. Student owns the notes; callers receive an immutable snapshot.
 */
public final class Student {
    private final StudentId id;
    private final StudentRef ref;
    private final StudentFirstName firstName;
    private final StudentLastName lastName;
    private final StudentEmail email;
    private final CompanyName company;
    private final StudentPhone phone;
    private final PostalAddress homeAddress;
    private final PostalAddress correspondenceAddress;
    private final LocalDate registeredOn;
    private final StudentStatusEnum status;
    private final boolean active;
    private final List<StudentNote> notes;

    private Student(StudentId id, StudentRef ref, StudentFirstName firstName,
                    StudentLastName lastName, StudentEmail email, CompanyName company,
                    StudentPhone phone, PostalAddress homeAddress, PostalAddress correspondenceAddress,
                    LocalDate registeredOn, StudentStatusEnum status, boolean active,
                    List<StudentNote> notes) {
        this.id = Guard.required(id, "Student id");
        this.ref = Guard.required(ref, "Student ref");
        this.firstName = Guard.required(firstName, "First name");
        this.lastName = Guard.required(lastName, "Last name");
        this.email = Guard.required(email, "Email");
        this.company = company;
        this.phone = phone;
        this.homeAddress = Guard.required(homeAddress, "Home address");
        this.correspondenceAddress = correspondenceAddress;
        this.registeredOn = Guard.required(registeredOn, "Registered on");
        this.status = Guard.required(status, "Status");
        this.active = active;
        this.notes = new ArrayList<>(List.copyOf(Guard.required(notes, "Notes")));
    }

    public static Student create(StudentRef ref, StudentFirstName firstName, StudentLastName lastName,
                                 StudentEmail email, CompanyName company, StudentPhone phone,
                                 PostalAddress homeAddress, PostalAddress correspondenceAddress,
                                 LocalDate registeredOn) {
        return new Student(StudentId.generate(), ref, firstName, lastName, email,
                company, phone, homeAddress, correspondenceAddress, registeredOn,
                StudentStatusEnum.ACTIVE, true, List.of());
    }

    /** Reconstitutes an existing aggregate, e.g. when a future adapter reads stored data. */
    public static Student restore(StudentId id, StudentRef ref, StudentFirstName firstName,
                                  StudentLastName lastName, StudentEmail email, CompanyName company,
                                  StudentPhone phone, PostalAddress homeAddress, PostalAddress correspondenceAddress,
                                  LocalDate registeredOn, StudentStatusEnum status, boolean active,
                                  List<StudentNote> notes) {
        return new Student(id, ref, firstName, lastName, email, company, phone,
                homeAddress, correspondenceAddress, registeredOn, status, active, notes);
    }

    public void addNote(StudentNote note) {
        notes.add(Guard.required(note, "Note"));
    }

    public StudentId getId() { return id; }
    public StudentRef getRef() { return ref; }
    public StudentFirstName getFirstName() { return firstName; }
    public StudentLastName getLastName() { return lastName; }
    public StudentEmail getEmail() { return email; }
    public CompanyName getCompany() { return company; }
    public StudentPhone getPhone() { return phone; }
    public PostalAddress getHomeAddress() { return homeAddress; }
    public PostalAddress getCorrespondenceAddress() { return correspondenceAddress; }
    public LocalDate getRegisteredOn() { return registeredOn; }
    public StudentStatusEnum getStatus() { return status; }
    public boolean isActive() { return active; }
    public List<StudentNote> getNotes() { return List.copyOf(notes); }
}
