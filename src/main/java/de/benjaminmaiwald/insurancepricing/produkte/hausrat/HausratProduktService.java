package de.benjaminmaiwald.insurancepricing.produkte.hausrat;

import de.benjaminmaiwald.insurancepricing.common.exceptions.NoSuchEntityException;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerEntity;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerMapper;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Validated
@Service
@Slf4j
@RequiredArgsConstructor
public class HausratProduktService {

    private final HausratProduktRepository hausratProduktRepository;
    private final VersicherungsnehmerService versicherungsnehmerService;
    private final HausratProduktMapper hausratProduktMapper;
    private final VersicherungsnehmerMapper versicherungsnehmerMapper;

    /**
     * Erstellt ein neues HausratProdukt basierend auf dem gegebenen HausratProduktRequest.
     *
     * @param hausratProduktRequest Der Request, der die Daten für das neue HausratProdukt enthält.
     * @return Eine Response, die das neu erstellte HausratProdukt repräsentiert.
     * @throws NoSuchEntityException wenn kein Versicherungsnehmer mit der ID aus dem Request gefunden
     *                               wird.
     */
    public HausratProduktResponse create(HausratProduktRequest hausratProduktRequest) {
        VersicherungsnehmerEntity versicherungsnehmer =
                versicherungsnehmerService.getVersicherungsnehmer(
                        hausratProduktRequest.idVersicherungsnehmer());
        HausratProduktEntity newHausratProdukt =
                hausratProduktRepository.save(
                        hausratProduktMapper.map(
                                hausratProduktRequest,
                                versicherungssummeBerechnen(
                                        hausratProduktRequest.varianteHausrat(), hausratProduktRequest.wohnflaecheQm()),
                                versicherungsnehmer));
        log.info("Es wurde ein neues HausratProdukt angelegt, mit der id: {}", newHausratProdukt.getId());
        return hausratProduktMapper.map(
                newHausratProdukt, versicherungsnehmerMapper.map(versicherungsnehmer));
    }

    /**
     * Gibt das HausratProdukt mit der gegebenen ID zurück.
     *
     * @param id Die ID des gesuchten HausratProdukts.
     * @return Die HausratProduktEntity mit der gegebenen ID.
     * @throws NoSuchEntityException wenn kein HausratProdukt mit der gegebenen ID gefunden wird.
     */
    public HausratProduktEntity getHausratProdukt(long id) {
        return hausratProduktRepository
                .findById(id)
                .orElseThrow(
                        () -> new NoSuchEntityException("Kein HausratProdukt mit der Id: " + id + " gefunden"));
    }

    /**
     * Gibt eine Response zurück, die das HausratProdukt mit der gegebenen ID repräsentiert.
     *
     * @param id Die ID des gesuchten HausratProdukts.
     * @return Eine Response, die das HausratProdukt mit der gegebenen ID repräsentiert.
     * @throws NoSuchEntityException wenn kein HausratProdukt mit der gegebenen ID gefunden wird.
     */
    public HausratProduktResponse getHausratProduktResponse(long id) {
        HausratProduktEntity hausratProdukt = getHausratProdukt(id);
        return hausratProduktMapper.map(
                hausratProdukt, versicherungsnehmerMapper.map(hausratProdukt.getVersicherungsnehmer()));
    }

    /**
     * Berechnet die Versicherungssumme aufgrund der gewählten Hausrats Versicherungsvariante und den
     * Quadratmeter in ganzen positiven Werten.
     *
     * @param varianteHausrat Die gewählte Produktvariante der Hausratversicherung. Nicht null.
     * @param wohnflaecheQm   Die Anzahl der Quadratmeter der zu versichernden Fläche.
     * @return Die berechnete Versicherungssumme, basierend auf der Produktvariante und der Anzahl der
     * Quadratmeter.
     * @throws IllegalArgumentException wenn wohnflaecheQm kleiner oder gleich 0 ist.
     */
    public int versicherungssummeBerechnen(ProduktVarianteHausrat varianteHausrat, @Positive int wohnflaecheQm) {
        return varianteHausrat.getValue() * wohnflaecheQm;
    }
}
