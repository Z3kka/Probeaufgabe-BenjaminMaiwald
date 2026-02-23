package de.benjaminmaiwald.insurancepricing.utils.clients;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import tools.jackson.databind.ObjectMapper;

@RequiredArgsConstructor
public abstract class ApiTestClient<U> {
  private final MockMvc mockMvc;

  private final ObjectMapper objectMapper;

  private final TestControllerUrl url;

  private final Class<U> clazz;

  /**
   * Legt ein neues Element in der Datenbank an. Prüft ob der Request mit Status 200 erfolgreich
   * war.
   *
   * @param input Der Request mit allen anzulegenden Daten
   * @return Die Response mit allen angelegten Daten
   */
  @SneakyThrows
  public <T> U postWithResponse(final T input) {
    var postResult = postToController(input).andExpect(status().isOk()).andReturn();
    return objectMapper.readValue(
        postResult.getResponse().getContentAsString(StandardCharsets.UTF_8), clazz);
  }

  /**
   * Legt ein neues Element in der Datenbank an
   *
   * @param input Der Request mit allen anzulegenden Daten
   * @return Die ResultActions des Requests
   */
  @SneakyThrows
  public <T> ResultActions postToController(final T input) {
    return mockMvc.perform(
        post(url.getLink())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(input)));
  }

  /**
   * Holt das Element mit der entsprechenden id aus der Datenbank. Prüft ob der Request mit Status
   * 200 erfolgreich war.
   *
   * @param id Die id des gesuchten Elements
   * @return Das gefundene Element
   */
  @SneakyThrows
  public U getWithResponse(final long id) {
    var postResult = getToController(id).andExpect(status().isOk()).andReturn();
    return objectMapper.readValue(
        postResult.getResponse().getContentAsString(StandardCharsets.UTF_8), clazz);
  }

  /**
   * Holt das Element mit der entsprechenden id aus der Datenbank.
   *
   * @param id Die id des gesuchten Elements
   * @return Die ResultActions des Requests
   */
  @SneakyThrows
  public ResultActions getToController(final long id) {
    return mockMvc.perform(get(url.getLink() + "/" + id));
  }
}
