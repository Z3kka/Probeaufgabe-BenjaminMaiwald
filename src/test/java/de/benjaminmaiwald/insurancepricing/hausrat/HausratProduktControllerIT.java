package de.benjaminmaiwald.insurancepricing.hausrat;

import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerRequest;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerResponse;
import de.benjaminmaiwald.insurancepricing.produkte.hausrat.HausratProduktRequest;
import de.benjaminmaiwald.insurancepricing.produkte.hausrat.HausratProduktResponse;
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

import static de.benjaminmaiwald.insurancepricing.utils.CompareObjects.compareHausratProdukt;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@Transactional
@SpringBootTest
class HausratProduktControllerIT {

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
    void create_HausratProdukt() {
        VersicherungsnehmerRequest versicherungsnehmerRequest =
                new VersicherungsnehmerRequest("Peter", "Maier", "peter.maier@gmail.com");

        VersicherungsnehmerResponse versicherungsnehmerResponse =
                versicherungsnehmerClient.postWithResponse(versicherungsnehmerRequest);

        HausratProduktRequest hausratProduktRequest =
                new HausratProduktRequest(
                        versicherungsnehmerResponse.id(), ProduktVarianteHausrat.OPTIMAL, 47);

        HausratProduktResponse hausratProduktResponse =
                hausratProduktClient.postWithResponse(hausratProduktRequest);
        assertThat(hausratProduktResponse.versicherungsnehmer().id())
                .isEqualTo(versicherungsnehmerResponse.id());

        compareHausratProdukt(
                hausratProduktResponse, hausratProduktRequest, versicherungsnehmerRequest);
    }

    @Test
    void get_HausratProdukt() {
        VersicherungsnehmerRequest versicherungsnehmerRequest =
                new VersicherungsnehmerRequest("Peter", "Maier", "peter.maier@gmail.com");

        VersicherungsnehmerResponse versicherungsnehmerResponse =
                versicherungsnehmerClient.postWithResponse(versicherungsnehmerRequest);

        HausratProduktRequest hausratProduktRequest =
                new HausratProduktRequest(
                        versicherungsnehmerResponse.id(), ProduktVarianteHausrat.OPTIMAL, 47);

        HausratProduktResponse postReponse =
                hausratProduktClient.postWithResponse(hausratProduktRequest);

        HausratProduktResponse getResponse = hausratProduktClient.getWithResponse(postReponse.id());

        assertThat(getResponse.versicherungsnehmer().id()).isEqualTo(versicherungsnehmerResponse.id());

        compareHausratProdukt(getResponse, hausratProduktRequest, versicherungsnehmerRequest);
    }

    @Test
    void get_HausratProdukt_throws_NotFound_On_Wrong_Id() throws Exception {
        hausratProduktClient.getToController(1337).andExpect(status().isNotFound());
    }

    @Test
    void post_HausratProdukt_throws_BadRequest_On_Wrong_Data() throws Exception {
        int negativeWohnfläche = -345;

        hausratProduktClient
                .postToController(
                        new HausratProduktRequest(123, ProduktVarianteHausrat.OPTIMAL, negativeWohnfläche))
                .andExpect(status().isBadRequest());
    }
}
