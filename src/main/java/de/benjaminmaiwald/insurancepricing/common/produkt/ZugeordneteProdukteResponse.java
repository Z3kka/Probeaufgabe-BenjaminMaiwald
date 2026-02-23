package de.benjaminmaiwald.insurancepricing.common.produkt;

import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerResponse;

import java.util.List;

public record ZugeordneteProdukteResponse(
        VersicherungsnehmerResponse versicherungsnehmer, List<ProduktResponse> produkte) {}
