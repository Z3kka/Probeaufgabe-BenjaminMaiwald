package de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer;

import org.springframework.stereotype.Service;

@Service
public class VersicherungsnehmerMapper {
  /**
   * Wandelt einen VersicherungsnehmerRequest in eine VersicherungsnehmerEntity um.
   *
   * @param request Der VersicherungsnehmerRequest, der in eine VersicherungsnehmerEntity
   *     umgewandelt werden soll.
   * @return Eine VersicherungsnehmerEntity, die den Daten im gegebenen VersicherungsnehmerRequest
   *     entspricht.
   */
  public VersicherungsnehmerEntity map(VersicherungsnehmerRequest request) {
    VersicherungsnehmerEntity entity = new VersicherungsnehmerEntity();
    entity.setVorname(request.vorname());
    entity.setNachname(request.nachname());
    entity.setEmailAdresse(request.emailAdresse());
    return entity;
  }

  /**
   * Wandelt eine VersicherungsnehmerEntity in eine VersicherungsnehmerResponse um.
   *
   * @param entity Die VersicherungsnehmerEntity, die in eine VersicherungsnehmerResponse
   *     umgewandelt werden soll.
   * @return Eine VersicherungsnehmerResponse, die den Daten in der gegebenen
   *     VersicherungsnehmerEntity entspricht.
   */
  public VersicherungsnehmerResponse map(VersicherungsnehmerEntity entity) {
    return new VersicherungsnehmerResponse(
        entity.getId(), entity.getVorname(), entity.getNachname(), entity.getEmailAdresse());
  }
}
