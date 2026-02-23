package de.benjaminmaiwald.insurancepricing.versicherungsnehmer;


import de.benjaminmaiwald.insurancepricing.common.produkt.ProduktResponse;
import de.benjaminmaiwald.insurancepricing.common.produkt.ZugeordneteProdukteResponse;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerRequest;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerResponse;
import de.benjaminmaiwald.insurancepricing.produkte.hausrat.HausratProduktRequest;
import de.benjaminmaiwald.insurancepricing.produkte.hausrat.ProduktVarianteHausrat;
import de.benjaminmaiwald.insurancepricing.utils.clients.HausratProduktApiTestClient;
import de.benjaminmaiwald.insurancepricing.utils.clients.VersicherungsnehmerApiTestClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.stream.Stream;

import static de.benjaminmaiwald.insurancepricing.utils.CompareObjects.compareVersicherungsnehmer;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
@Transactional
class VersicherungsnehmerControllerIT {

    private VersicherungsnehmerApiTestClient versicherungsnehmerClient;
    private HausratProduktApiTestClient hausratProduktClient;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        versicherungsnehmerClient = new VersicherungsnehmerApiTestClient(mockMvc, objectMapper);
        hausratProduktClient = new HausratProduktApiTestClient(mockMvc, objectMapper);
    }

    @Test
    void create_Versicherungsnehmer() {
        VersicherungsnehmerRequest versicherungsnehmerRequest =
                new VersicherungsnehmerRequest("Peter", "Maier", "peter.maier@gmail.com");

        VersicherungsnehmerResponse versicherungsnehmerResponse =
                versicherungsnehmerClient.postWithResponse(versicherungsnehmerRequest);

        compareVersicherungsnehmer(versicherungsnehmerRequest, versicherungsnehmerResponse);
    }

    @Test
    void get_Versicherungsnehmer() {
        VersicherungsnehmerRequest versicherungsnehmerRequest =
                new VersicherungsnehmerRequest("Peter", "Maier", "peter.maier@gmail.com");

        VersicherungsnehmerResponse versicherungsnehmerGetResponse =
                versicherungsnehmerClient.postWithResponse(versicherungsnehmerRequest);

        VersicherungsnehmerResponse versicherungsnehmerResponse =
                versicherungsnehmerClient.getWithResponse(versicherungsnehmerGetResponse.id());

        compareVersicherungsnehmer(versicherungsnehmerRequest, versicherungsnehmerResponse);
    }

    @Test
    void get_zugeordneteProdukte() {
        VersicherungsnehmerRequest versicherungsnehmerRequest =
                new VersicherungsnehmerRequest("Peter", "Maier", "peter.maier@gmail.com");

        VersicherungsnehmerResponse versicherungsnehmerResponse =
                versicherungsnehmerClient.postWithResponse(versicherungsnehmerRequest);

        HausratProduktRequest hausratProduktRequest1 =
                new HausratProduktRequest(
                        versicherungsnehmerResponse.id(), ProduktVarianteHausrat.OPTIMAL, 47);
        HausratProduktRequest hausratProduktRequest2 =
                new HausratProduktRequest(
                        versicherungsnehmerResponse.id(), ProduktVarianteHausrat.KOMPAKT, 167);
        HausratProduktRequest hausratProduktRequest3 =
                new HausratProduktRequest(
                        versicherungsnehmerResponse.id(), ProduktVarianteHausrat.KOMPAKT, 93);

        List<Long> hausratProduktIds =
                Stream.of(hausratProduktRequest1, hausratProduktRequest2, hausratProduktRequest3)
                        .map(request -> hausratProduktClient.postWithResponse(request).id())
                        .toList();

        ZugeordneteProdukteResponse zugeordneteProdukte =
                versicherungsnehmerClient.getWithResponseZugeordneteProdukte(
                        versicherungsnehmerResponse.id());

        compareVersicherungsnehmer(
                versicherungsnehmerRequest, zugeordneteProdukte.versicherungsnehmer());
        assertThat(zugeordneteProdukte.produkte()).hasSize(3);
        assertThat(zugeordneteProdukte.produkte().stream().map(ProduktResponse::id))
                .containsExactlyInAnyOrderElementsOf(hausratProduktIds);
    }

    @Test
    void get_Versicherungsnehmer_throws_NotFound_On_Wrong_Id() throws Exception {
        versicherungsnehmerClient.getToController(1337).andExpect(status().isNotFound());
    }

    @Test
    void post_Versicherungsnehmer_throws_BadRequest_On_Wrong_Data() throws Exception {
        String ungueltigeEmail = "pet@@@er.maier@gmail.com";

        versicherungsnehmerClient
                .postToController(new VersicherungsnehmerRequest("Peter", "Maier", ungueltigeEmail))
                .andExpect(status().isBadRequest());
    }
}
