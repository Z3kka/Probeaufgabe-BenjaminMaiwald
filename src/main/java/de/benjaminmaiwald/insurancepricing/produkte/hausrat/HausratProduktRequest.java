package de.benjaminmaiwald.insurancepricing.produkte.hausrat;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record HausratProduktRequest(
    long idVersicherungsnehmer,
    @NotNull ProduktVarianteHausrat varianteHausrat,
    @Positive @Max(999) int wohnflaecheQm) {}
