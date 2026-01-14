package mohammadnuridin.webmvc.controller;

import mohammadnuridin.webmvc.model.HelloRequest;
import mohammadnuridin.webmvc.model.HelloResponse;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BodyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void body() throws Exception {
        HelloRequest helloRequest = new HelloRequest();
        helloRequest.setName("Eko");

        mockMvc.perform(post("/body/hello")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .accept(MediaType.APPLICATION_JSON_VALUE)
                        .content(objectMapper.writeValueAsString(helloRequest)))
                .andExpectAll(
                        status().isOk(),
                        header().string(HttpHeaders.CONTENT_TYPE, Matchers.containsString(MediaType.APPLICATION_JSON_VALUE))
                ).andExpect(result -> {
                    String responseBody = result.getResponse().getContentAsString();
                    HelloResponse helloResponse = objectMapper.readValue(responseBody, HelloResponse.class);
                    Assertions.assertEquals("Hello Eko", helloResponse.getHello());
                });
    }
}