package de.benjaminmaiwald.insurancepricing.produkte.hausrat;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/insurancepricing/v1/hausrat")
@RequiredArgsConstructor
@Validated
@Tag(name = "Hausrat-Versicherung", description = "Berechnung und Verwaltung von Hausrat-Versicherungspolicen")
public class HausratProduktController {

    private final HausratProduktService hausratProduktService;

    @Operation(summary = "Hausrat-Produkt Details abrufen", description = "Liefert Details zu einer bestehenden Hausrat-Versicherung " +
            "inklusive berechneter Versicherungssumme.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produktdetails gefunden"),
            @ApiResponse(responseCode = "404", description = "Produkt-ID existiert nicht")
    })
    @GetMapping("/{id}")
    public HausratProduktResponse getHausratVersicherungById(@PathVariable long id) {
        return hausratProduktService.getHausratProduktResponse(id);
    }

    @Operation(summary = "Hausrat-Versicherung erstellen", description = "Berechnet die Versicherungssumme basierend auf der Variante " +
            "und Wohnfläche und verknüpft sie mit einem Versicherungsnehmer.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Versicherung erfolgreich berechnet und angelegt"),
            @ApiResponse(responseCode = "400", description = "Ungültige Fläche oder Variante"),
            @ApiResponse(responseCode = "404", description = "Versicherungsnehmer-ID nicht gefunden")
    })
    @PostMapping()
    public HausratProduktResponse createNewHausratVersicherung(@RequestBody @Valid HausratProduktRequest hausratProduktRequest) {
        return hausratProduktService.create(hausratProduktRequest);
    }
}