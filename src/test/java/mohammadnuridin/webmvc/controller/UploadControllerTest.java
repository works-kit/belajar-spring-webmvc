package mohammadnuridin.webmvc.controller;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class UploadControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void upload() throws Exception {
        mockMvc.perform(multipart("/upload/profile")
                        .file(new MockMultipartFile("profile", "profile.jpg", "image/jpg",
                                getClass().getResourceAsStream("/images/profile.jpg")))
                        .param("name", "Udin"))
                .andExpectAll(
                        status().isOk(),
                        content().string(Matchers.containsString("Success save profile Udin to upload\\profile.jpg"))
                );
    }
}