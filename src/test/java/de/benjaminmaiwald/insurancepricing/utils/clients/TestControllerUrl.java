package de.benjaminmaiwald.insurancepricing.utils.clients;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

// package private -> Soll nur im Client Package verwendet werden
@Getter
@RequiredArgsConstructor
enum TestControllerUrl {
    HAUSRAT_PRODUKT_CONTROLLER_URL("/insurancepricing/v1/hausrat"),
    VERSICHERUNGSNEHMER_CONTROLLER_URL("/insurancepricing/v1/versicherungsnehmer");

    private final String link;
}
