package de.benjaminmaiwald.insurancepricing.hausrat;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import de.benjaminmaiwald.insurancepricing.produkte.hausrat.HausratProduktService;
import de.benjaminmaiwald.insurancepricing.produkte.hausrat.ProduktVarianteHausrat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class HausratProduktServiceTest {

    @InjectMocks
    HausratProduktService sut;

    @BeforeEach
    void setup() {
    }

    @ParameterizedTest
    @CsvSource(
            nullValues = "null",
            delimiterString = ";",
            value = {
                    "KOMPAKT; 50; 32500",
                    "OPTIMAL; 30; 21000",
                    "KOMPAKT; 123; 79950",
                    "OPTIMAL; 212; 148400",
            })
    void versicherungssummeBerechnen_works(
            ProduktVarianteHausrat varianteHausrat, int wohnflaecheQm, int ergebnis) {
        assertThat(sut.versicherungssummeBerechnen(varianteHausrat, wohnflaecheQm))
                .isEqualTo(ergebnis);
    }
}
