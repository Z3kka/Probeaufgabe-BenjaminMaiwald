package de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record VersicherungsnehmerRequest(
    @NotBlank String vorname, @NotBlank String nachname, @NotBlank @Email String emailAdresse) {}
