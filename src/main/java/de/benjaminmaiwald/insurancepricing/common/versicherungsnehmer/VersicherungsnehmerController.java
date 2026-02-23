package de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer;

import de.benjaminmaiwald.insurancepricing.common.produkt.ZugeordneteProdukteResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/insurancepricing/v1/versicherungsnehmer")
@RequiredArgsConstructor
@Validated
@Tag(name = "Versicherungsnehmer", description = "Verwaltung von Kundendaten und deren Versicherungsverhältnissen")
public class VersicherungsnehmerController {

    private final VersicherungsnehmerService versicherungsnehmerService;

    @Operation(summary = "Einzelnen Versicherungsnehmer abrufen", description = "Liefert die Stammdaten eines Versicherungsnehmers anhand seiner ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Erfolgreich abgerufen"),
            @ApiResponse(responseCode = "404", description = "Versicherungsnehmer nicht gefunden")
    })
    @GetMapping("/{id}")
    public VersicherungsnehmerResponse getVersicherungsnehmer(@PathVariable long id) {
        return versicherungsnehmerService.getVersicherungsnehmerResponse(id);
    }

    @Operation(summary = "Zugeordnete Produkte abrufen", description = "Liefert eine Liste aller Versicherungsprodukte, " +
            "die diesem Kunden zugeordnet sind.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste erfolgreich generiert"),
            @ApiResponse(responseCode = "404", description = "Versicherungsnehmer nicht gefunden")
    })
    @GetMapping("/{id}/zugeordneteProdukte")
    public ZugeordneteProdukteResponse getZugeordneteProdukte(@PathVariable long id) {
        return versicherungsnehmerService.getZugeordneteProdukte(id);
    }

    @Operation(summary = "Neuen Versicherungsnehmer anlegen", description = "Erstellt einen neuen Datensatz für einen Versicherungsnehmer. " +
            "Validiert E-Mail und Pflichtfelder.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Versicherungsnehmer erfolgreich angelegt"),
            @ApiResponse(responseCode = "400", description = "Ungültige Eingabedaten (Validierungsfehler)")
    })
    @PostMapping()
    public VersicherungsnehmerResponse createNewVersicherungsnehmer(
            @RequestBody @Valid VersicherungsnehmerRequest versicherungsnehmerRequest) {
        return versicherungsnehmerService.create(versicherungsnehmerRequest);
    }
}