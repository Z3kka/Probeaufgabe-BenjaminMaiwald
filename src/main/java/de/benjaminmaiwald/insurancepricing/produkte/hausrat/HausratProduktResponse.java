package de.benjaminmaiwald.insurancepricing.produkte.hausrat;

import com.fasterxml.jackson.annotation.JsonInclude;
import de.benjaminmaiwald.insurancepricing.common.produkt.ProduktVariante;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerResponse;

import java.time.LocalDate;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_EMPTY;

@JsonInclude(NON_EMPTY)
public record HausratProduktResponse(
        long id,
        ProduktVariante produktVariante,
        ProduktVarianteHausrat varianteHausrat,
        int wohnflaecheQm,
        int versicherungssumme,
        LocalDate versicherungsDatum,
        VersicherungsnehmerResponse versicherungsnehmer) {
}
