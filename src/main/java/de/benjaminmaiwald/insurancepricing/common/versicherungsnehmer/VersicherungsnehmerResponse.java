package de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer;

public record VersicherungsnehmerResponse(
    long id, String vorname, String nachname, String emailAdresse) {}
