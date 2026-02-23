package de.benjaminmaiwald.insurancepricing.common.produkt;

import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@MappedSuperclass
public abstract class ProduktEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "versicherungssumme",  nullable = false)
    private int versicherungssumme;

    @Column(name = "versicherungs_datum", nullable = false)
    private LocalDate versicherungsDatum;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "versicherungsnehmer_id", referencedColumnName = "id",  nullable = false)
    private VersicherungsnehmerEntity versicherungsnehmer;

    @PrePersist
    protected void onCreate() {
        if (this.versicherungsDatum == null) {
            this.versicherungsDatum = LocalDate.now();
        }
    }
}
