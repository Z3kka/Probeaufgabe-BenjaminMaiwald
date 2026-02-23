package de.benjaminmaiwald.insurancepricing.utils.clients;

import static de.benjaminmaiwald.insurancepricing.utils.clients.TestControllerUrl.HAUSRAT_PRODUKT_CONTROLLER_URL;

import de.benjaminmaiwald.insurancepricing.produkte.hausrat.HausratProduktResponse;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

public class HausratProduktApiTestClient extends ApiTestClient<HausratProduktResponse> {

  public HausratProduktApiTestClient(MockMvc mockMvc, ObjectMapper objectMapper) {
    super(mockMvc, objectMapper, HAUSRAT_PRODUKT_CONTROLLER_URL, HausratProduktResponse.class);
  }
}
