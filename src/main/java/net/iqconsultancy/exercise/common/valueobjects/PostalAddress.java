package net.iqconsultancy.exercise.common.valueobjects;

import net.iqconsultancy.exercise.common.Guard;

public record PostalAddress(
        StreetName street,
        HouseNumber houseNumber,
        PostalCode postalCode,
        CityName city,
        CountryCode countryCode
) {
    public PostalAddress {
        Guard.required(street, "Street");
        Guard.required(postalCode, "Postal code");
        Guard.required(city, "City");
        Guard.required(countryCode, "Country code");
    }
}
