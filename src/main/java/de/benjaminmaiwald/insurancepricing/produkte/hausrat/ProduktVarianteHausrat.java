package de.benjaminmaiwald.insurancepricing.produkte.hausrat;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ProduktVarianteHausrat {
  KOMPAKT(650),
  OPTIMAL(700);

  private final int value;
}
