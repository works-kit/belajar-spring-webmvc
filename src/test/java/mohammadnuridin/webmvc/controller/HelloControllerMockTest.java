package mohammadnuridin.webmvc.controller;

import mohammadnuridin.webmvc.service.HelloService;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class HelloControllerMockTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HelloService helloService;

    @Test
    void helloGuest() throws Exception {
        Mockito.when(helloService.hello(Mockito.anyString()))
                .thenReturn("Hello Guest");

        mockMvc.perform(get("/hello")
                        .queryParam("name", ""))
                .andExpectAll(
                        status().isOk(),
                        content().string(Matchers.containsString("Hello Guest"))
                );
    }

    @Test
    void helloPost() throws Exception {
        Mockito.when(helloService.hello(Mockito.anyString()))
                .thenReturn("Hello Guest");

        mockMvc.perform(post("/hello")
                        .queryParam("name", ""))
                .andExpectAll(
                    status().isMethodNotAllowed()
                );
    }

    @Test
    void helloName() throws Exception {
        Mockito.when(helloService.hello(Mockito.anyString()))
                .thenReturn("Hello Eko");

        mockMvc.perform(
                get("/hello").queryParam("name", "Eko")
        ).andExpectAll(
                status().isOk(),
                content().string(Matchers.containsString("Hello Eko"))
        );
    }
}