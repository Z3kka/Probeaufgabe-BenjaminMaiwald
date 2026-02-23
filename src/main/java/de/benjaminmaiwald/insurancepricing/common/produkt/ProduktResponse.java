package de.benjaminmaiwald.insurancepricing.common.produkt;

import java.time.LocalDate;

public record ProduktResponse(long id, int versicherungssumme, LocalDate versicherungsDatum) {
}