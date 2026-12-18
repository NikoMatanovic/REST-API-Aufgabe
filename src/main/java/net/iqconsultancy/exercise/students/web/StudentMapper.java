package net.iqconsultancy.exercise.students.web;

import net.iqconsultancy.exercise.common.SingleValue;
import net.iqconsultancy.exercise.common.refs.StudentRef;
import net.iqconsultancy.exercise.common.valueobjects.*;
import net.iqconsultancy.exercise.students.domain.*;
import net.iqconsultancy.exercise.students.service.CreateStudentCommand;
import net.iqconsultancy.exercise.students.web.dto.*;

public final class StudentMapper {
    private StudentMapper() {}

    public static CreateStudentCommand toCommand(CreateStudentRequest request) {
        return new CreateStudentCommand(
                new StudentRef(request.ref()),
                new StudentFirstName(request.firstName()),
                new StudentLastName(request.lastName()),
                new StudentEmail(request.email()),
                request.company() == null ? null : new CompanyName(request.company()),
                request.phone() == null ? null : new StudentPhone(request.phone()),
                toAddress(request.homeAddress()),
                toAddress(request.correspondenceAddress()),
                request.registeredOn()
        );
    }

    public static StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId().value().toString(),
                student.getRef().value(),
                student.getFirstName().value(),
                student.getLastName().value(),
                student.getEmail().value(),
                valueOf(student.getCompany()),
                valueOf(student.getPhone()),
                toAddressResponse(student.getHomeAddress()),
                toAddressResponse(student.getCorrespondenceAddress()),
                student.getRegisteredOn(),
                student.getStatus(),
                student.isActive(),
                student.getNotes().stream().map(StudentMapper::toNoteResponse).toList()
        );
    }

    private static PostalAddress toAddress(PostalAddressRequest request) {
        if (request == null) return null;
        return new PostalAddress(
                new StreetName(request.street()),
                request.houseNumber() == null ? null : new HouseNumber(request.houseNumber()),
                new PostalCode(request.postalCode()),
                new CityName(request.city()),
                new CountryCode(request.countryCode())
        );
    }

    private static PostalAddressResponse toAddressResponse(PostalAddress address) {
        if (address == null) return null;
        return new PostalAddressResponse(address.street().value(), valueOf(address.houseNumber()),
                address.postalCode().value(), address.city().value(), address.countryCode().value());
    }

    private static StudentNoteResponse toNoteResponse(StudentNote note) {
        return new StudentNoteResponse(note.id().value().toString(), note.kind(),
                note.text().value(), note.recordedAt());
    }

    private static String valueOf(SingleValue<String> value) {
        return value == null ? null : value.value();
    }
}
