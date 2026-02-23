package de.benjaminmaiwald.insurancepricing.utils.clients;

import static de.benjaminmaiwald.insurancepricing.utils.clients.TestControllerUrl.VERSICHERUNGSNEHMER_CONTROLLER_URL;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.benjaminmaiwald.insurancepricing.common.produkt.ZugeordneteProdukteResponse;
import de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer.VersicherungsnehmerResponse;
import java.nio.charset.StandardCharsets;
import lombok.SneakyThrows;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

public class VersicherungsnehmerApiTestClient extends ApiTestClient<VersicherungsnehmerResponse> {

  private final MockMvc mockMvc;
  private final ObjectMapper objectMapper;

  public VersicherungsnehmerApiTestClient(MockMvc mockMvc, ObjectMapper objectMapper) {
    super(
        mockMvc,
        objectMapper,
        VERSICHERUNGSNEHMER_CONTROLLER_URL,
        VersicherungsnehmerResponse.class);
    this.mockMvc = mockMvc;
    this.objectMapper = objectMapper;
  }

  /**
   * Liefert für die id eines Versicherungsnehmers, alle diesem zugeordneten Produkte. Prüft ob der
   * Request mit Status 200 erfolgreich war.
   *
   * @param id Die id des Versicherungsnehmers
   * @return Ein Objekt das Informationen über den Versicherungsnehmer enthält, sowie alle
   *     zugeordneten Produkte
   */
  @SneakyThrows
  public ZugeordneteProdukteResponse getWithResponseZugeordneteProdukte(final long id) {
    var postResult =
        mockMvc
            .perform(
                get(
                    VERSICHERUNGSNEHMER_CONTROLLER_URL.getLink()
                        + "/"
                        + id
                        + "/zugeordneteProdukte"))
            .andExpect(status().isOk())
            .andReturn();
    return objectMapper.readValue(
        postResult.getResponse().getContentAsString(StandardCharsets.UTF_8),
        ZugeordneteProdukteResponse.class);
  }
}
