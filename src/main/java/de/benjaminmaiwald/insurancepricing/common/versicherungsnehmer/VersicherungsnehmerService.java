package de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer;

import de.benjaminmaiwald.insurancepricing.common.exceptions.NoSuchEntityException;
import de.benjaminmaiwald.insurancepricing.common.produkt.ProduktMapper;
import de.benjaminmaiwald.insurancepricing.common.produkt.ZugeordneteProdukteResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class VersicherungsnehmerService {

  private final VersicherungsnehmerRepository versicherungsnehmerRepository;
  private final VersicherungsnehmerMapper versicherungsnehmerMapper;
  private final ProduktMapper produktMapper;

  /**
   * Gibt den Versicherungsnehmer mit der gegebenen ID zurück.
   *
   * @param id Die ID des gesuchten Versicherungsnehmers
   * @return Die Versicherungsnehmer Entity mit der gegebenen ID.
   * @throws NoSuchEntityException wenn kein Versicherungsnehmer mit der gegebenen ID gefunden wird.
   */
  public VersicherungsnehmerEntity getVersicherungsnehmer(long id) {
    return versicherungsnehmerRepository
        .findById(id)
        .orElseThrow(
            () ->
                new NoSuchEntityException(
                    "Keinen Versicherungsnehmer mit der Id: " + id + " gefunden"));
  }

  /**
   * Gibt eine Response zurück, die den Versicherungsnehmer mit der gegebenen ID repräsentiert.
   *
   * @param id Die ID des gesuchten Versicherungsnehmers
   * @return Eine Response, die den Versicherungsnehmer mit der gegebenen ID repräsentiert.
   * @throws NoSuchEntityException wenn kein Versicherungsnehmer mit der gegebenen ID gefunden wird.
   */
  public VersicherungsnehmerResponse getVersicherungsnehmerResponse(long id) {
    return versicherungsnehmerMapper.map(getVersicherungsnehmer(id));
  }

  /**
   * Gibt eine Response zurück, die die Produkte repräsentiert, die dem Versicherungsnehmer mit der gegebenen ID zugeordnet sind.
   *
   * @param id Die ID des Versicherungsnehmers, dessen zugeordnete Produkte gesucht werden.
   * @return Eine Response, die die Produkte repräsentiert, die dem Versicherungsnehmer mit der gegebenen ID zugeordnet sind.
   * @throws NoSuchEntityException wenn kein Versicherungsnehmer mit der gegebenen ID gefunden wird.
   */
  public ZugeordneteProdukteResponse getZugeordneteProdukte(long id) {
    return produktMapper.map(getVersicherungsnehmer(id));
  }

  /**
   * Erstellt einen neuen Versicherungsnehmer basierend auf dem gegebenen VersicherungsnehmerRequest.
   *
   * @param versicherungsnehmerRequest Der Request, der die Daten für den neuen Versicherungsnehmer enthält.
   * @return Eine Response, die den neu erstellten Versicherungsnehmer repräsentiert.
   */
  public VersicherungsnehmerResponse create(VersicherungsnehmerRequest versicherungsnehmerRequest) {
    VersicherungsnehmerEntity newVersicherungsnehmer =
        versicherungsnehmerRepository.save(
            versicherungsnehmerMapper.map(versicherungsnehmerRequest));
    log.info("Es wurde ein neuer Versicherungsnehmer gespeichert, mit der id: {}", newVersicherungsnehmer.getId());
    return versicherungsnehmerMapper.map(newVersicherungsnehmer);
  }
}
