package de.benjaminmaiwald.insurancepricing.produkte.hausrat;

import de.benjaminmaiwald.insurancepricing.common.produkt.ProduktEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "hausrat_produkt", schema = "public")
public class HausratProduktEntity extends ProduktEntity {

  @Column(name = "variante_hausrat",  nullable = false)
  @NotNull
  @Enumerated(EnumType.STRING)
  private ProduktVarianteHausrat varianteHausrat;

  @Column(name = "wohnflaeche_qm", nullable = false)
  @Positive
  private int wohnflaecheQm;
}
