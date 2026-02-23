package de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer;

import de.benjaminmaiwald.insurancepricing.produkte.hausrat.HausratProduktEntity;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.LinkedHashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "versicherungsnehmer", schema = "public")
public class VersicherungsnehmerEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private long id;

  @Column(name = "vorname", nullable = false)
  @NotBlank
  private String vorname;

  @Column(name = "nachname", nullable = false)
  @NotBlank
  private String nachname;

  @Column(name = "email_adresse", nullable = false, unique = true)
  @Email
  @NotBlank
  private String emailAdresse;

  @Valid
  @OneToMany(mappedBy = "versicherungsnehmer", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<HausratProduktEntity> produkteHausrat = new LinkedHashSet<>();

  public void setVorname(@NotBlank String vorname) {
    this.vorname = vorname.trim();
  }

  public void setNachname(@NotBlank String nachname) {
    this.nachname = nachname.trim();
  }

  public void setEmailAdresse(@NotBlank String emailAdresse) {
    this.emailAdresse = emailAdresse.trim().toLowerCase();
  }

  public void addHausratProdukt(HausratProduktEntity produkt) {
    produkteHausrat.add(produkt);
    produkt.setVersicherungsnehmer(this);
  }

  public void removeHausratProdukt(HausratProduktEntity produkt) {
    produkteHausrat.remove(produkt);
    produkt.setVersicherungsnehmer(null);
  }
}