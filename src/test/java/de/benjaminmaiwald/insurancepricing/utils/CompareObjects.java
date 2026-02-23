package de.benjaminmaiwald.insurancepricing.utils;

import static org.assertj.core.api.Assertions.assertThat;

import de.benjaminmaiwald.insurancepricing.common.produkt.ProduktVariante;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerRequest;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerResponse;
import de.benjaminmaiwald.insurancepricing.produkte.hausrat.HausratProduktRequest;
import de.benjaminmaiwald.insurancepricing.produkte.hausrat.HausratProduktResponse;

public class CompareObjects {

  public static void compareHausratProdukt(
      HausratProduktResponse hausratProduktResponse,
      HausratProduktRequest hausratProduktRequest,
      VersicherungsnehmerRequest versicherungsnehmerRequest) {
    assertThat(hausratProduktResponse.produktVariante()).isEqualTo(ProduktVariante.HAUSRAT);
    assertThat(hausratProduktResponse.varianteHausrat())
        .isEqualTo(hausratProduktRequest.varianteHausrat());
    assertThat(hausratProduktResponse.wohnflaecheQm())
        .isEqualTo(hausratProduktRequest.wohnflaecheQm());
    assertThat(hausratProduktResponse.versicherungsnehmer().vorname())
        .isEqualTo(versicherungsnehmerRequest.vorname());
    assertThat(hausratProduktResponse.versicherungsnehmer().nachname())
        .isEqualTo(versicherungsnehmerRequest.nachname());
    assertThat(hausratProduktResponse.versicherungsnehmer().emailAdresse())
        .isEqualTo(versicherungsnehmerRequest.emailAdresse());
  }

  public static void compareVersicherungsnehmer(
      VersicherungsnehmerRequest versicherungsnehmerRequest,
      VersicherungsnehmerResponse versicherungsnehmerResponse) {
    assertThat(versicherungsnehmerRequest.vorname())
        .isEqualTo(versicherungsnehmerResponse.vorname());
    assertThat(versicherungsnehmerRequest.nachname())
        .isEqualTo(versicherungsnehmerResponse.nachname());
    assertThat(versicherungsnehmerRequest.emailAdresse())
        .isEqualTo(versicherungsnehmerResponse.emailAdresse());
  }
}
