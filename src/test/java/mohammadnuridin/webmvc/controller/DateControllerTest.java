package mohammadnuridin.webmvc.controller;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.MockMvcBuilder.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.*;

@SpringBootTest
@AutoConfigureMockMvc
class DateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void date() throws Exception {
        mockMvc.perform(get("/date").queryParam("date", "2020-10-20"))
                .andExpectAll(
                        status().isOk(),
                        content().string(Matchers.containsString("Date : 20201020"))
                );
    }

    @Test
    void count() throws Exception {
        mockMvc.perform(get("/count").queryParam("count", "1"))
                .andExpectAll(
                        status().isOk(),
                        content().string(Matchers.containsString("1"))
                );
    }

    @Test
    void testReturn() throws Exception {
        mockMvc.perform(
                get("/return-date").queryParam("date", "2020-10-20")
        ).andExpectAll(
                status().isOk(),
                content().string(Matchers.containsString("Date : 20201020"))
        );
    }
}