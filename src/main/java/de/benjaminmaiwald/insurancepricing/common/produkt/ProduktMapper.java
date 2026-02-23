package de.benjaminmaiwald.insurancepricing.common.produkt;

import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerEntity;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerMapper;
import de.benjaminmaiwald.insurancepricing.produkte.hausrat.HausratProduktEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProduktMapper {

    private final VersicherungsnehmerMapper versicherungsnehmerMapper;

    /**
     * Wandelt eine VersicherungsnehmerEntity in eine ZugeordneteProdukteResponse um.
     *
     * @param versicherungsnehmer Die VersicherungsnehmerEntity, die in eine
     *                            ZugeordneteProdukteResponse umgewandelt werden soll.
     * @return Eine ZugeordneteProdukteResponse, enthält den Versicherungsnehmer und alle zugeordneten
     * Produkte
     */
    public ZugeordneteProdukteResponse map(VersicherungsnehmerEntity versicherungsnehmer) {
        return new ZugeordneteProdukteResponse(
                versicherungsnehmerMapper.map(versicherungsnehmer),
                versicherungsnehmer.getProdukteHausrat().stream().map(this::map).toList());
    }

    /**
     * Wandelt ein Produkt in eine ProduktResponse um. Mapped dabei das allgemeine Produkt in die
     * spezifische Ausprägung der Response um.
     *
     * @param produkt Das Produkt, das in eine ProduktResponse umgewandelt werden soll.
     * @return Eine ProduktResponse, die den Daten im gegebenen Produkt entspricht.
     * @throws IllegalStateException wenn das Produkt nicht in eine ProduktResponse umgewandelt werden
     *                               kann, weil ein neues Produkt noch nicht registriert wurde.
     */
    public ProduktResponse map(ProduktEntity produkt) {
        return switch (produkt) {
            case HausratProduktEntity hausratProdukt -> new ProduktResponse(
                    hausratProdukt.getId(),
                    hausratProdukt.getVersicherungssumme(),
                    hausratProdukt.getVersicherungsDatum());
            // Hier weitere Produkte hinzufügen
            default -> throw new IllegalStateException(
                    "Das Mapping für dieses Produkt ist noch nicht registriert");
        };
    }
}
