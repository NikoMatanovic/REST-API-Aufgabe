package net.iqconsultancy.exercise.students.web.dto;

import net.iqconsultancy.exercise.common.valueobjects.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PostalAddressRequest(
        @NotBlank @Size(max = StreetName.MAX_LENGTH) String street,
        @Size(max = HouseNumber.MAX_LENGTH) @Pattern(regexp = "(?s).*\\S.*") String houseNumber,
        @NotBlank @Size(max = PostalCode.MAX_LENGTH) String postalCode,
        @NotBlank @Size(max = CityName.MAX_LENGTH) String city,
        @NotBlank @Pattern(regexp = "[A-Z]{2}") String countryCode
) {}
