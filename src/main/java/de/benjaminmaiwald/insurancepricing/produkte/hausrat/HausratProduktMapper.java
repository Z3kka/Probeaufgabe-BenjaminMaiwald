package de.benjaminmaiwald.insurancepricing.produkte.hausrat;

import de.benjaminmaiwald.insurancepricing.common.produkt.ProduktVariante;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerEntity;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HausratProduktMapper {
    /**
     * Wandelt einen HausratProduktRequest in eine HausratProduktEntity um.
     *
     * @param request             Der HausratProduktRequest, der in eine HausratProduktEntity umgewandelt werden
     *                            soll.
     * @param versicherungssumme  Die Versicherungssumme für das HausratProdukt.
     * @param versicherungsnehmer Die zugeordnete Versicherungsnehmer Entity für das HausratProdukt.
     * @return Eine HausratProduktEntity, die den Daten im gegebenen HausratProduktRequest entspricht.
     */
    public HausratProduktEntity map(HausratProduktRequest request, int versicherungssumme, VersicherungsnehmerEntity versicherungsnehmer) {
        HausratProduktEntity entity = new HausratProduktEntity();
        entity.setVarianteHausrat(request.varianteHausrat());
        entity.setWohnflaecheQm(request.wohnflaecheQm());
        entity.setVersicherungssumme(versicherungssumme);
        versicherungsnehmer.addHausratProdukt(entity);
        return entity;
    }

    /**
     * Wandelt eine HausratProduktEntity in eine HausratProduktResponse um.
     *
     * @param entity              Die HausratProduktEntity, die in eine HausratProduktResponse umgewandelt werden
     *                            soll.
     * @param versicherungsnehmer Die VersicherungsnehmerResponse, die dem HausratProdukt zugeordnet
     *                            ist.
     * @return Eine HausratProduktResponse, die den Daten in der gegebenen HausratProduktEntity
     * entspricht.
     */
    public HausratProduktResponse map(HausratProduktEntity entity, VersicherungsnehmerResponse versicherungsnehmer) {
        return new HausratProduktResponse(
                entity.getId(),
                ProduktVariante.HAUSRAT,
                entity.getVarianteHausrat(),
                entity.getWohnflaecheQm(),
                entity.getVersicherungssumme(),
                entity.getVersicherungsDatum(),
                versicherungsnehmer);
    }
}
