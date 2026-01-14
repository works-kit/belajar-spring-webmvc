package mohammadnuridin.webmvc.controller;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloGuest() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpectAll(
                        status().isOk(),
                        content().string(Matchers.containsString("Hello Guest"))
                );
    }

    @Test
    void helloNuridin() throws Exception {
        mockMvc.perform(get("/hello")
                        .queryParam("name", "Nuridin"))
                .andExpectAll(
                        status().isOk(),
                        content().string(Matchers.containsString("Hello Nuridin"))
                );
    }

    @Test
    void helloView() throws Exception {

        mockMvc.perform(get("/web/hello")
                .queryParam("name", "Eko"))
                .andExpectAll(
                        status().isOk(),
                        content().string(Matchers.containsString("Belajar View")),
                        content().string(Matchers.containsString("Hello Eko"))
                );
    }

    @Test
    void helloViewRedirect() throws Exception {

        mockMvc.perform(get("/web/hello")
                        .queryParam("name", ""))
                .andExpectAll(
                        status().is3xxRedirection()
                );
    }
}