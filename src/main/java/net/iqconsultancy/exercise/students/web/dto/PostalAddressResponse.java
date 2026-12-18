package net.iqconsultancy.exercise.students.web.dto;

public record PostalAddressResponse(String street, String houseNumber,
                                    String postalCode, String city, String countryCode) {}
