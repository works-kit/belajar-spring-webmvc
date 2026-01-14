package mohammadnuridin.webmvc.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class HelloServiceImplTest {

    @Autowired
    private HelloService helloService;

    @Test
    void testHello() {

        assertNotNull("Hello Guest", helloService.hello(null));
        assertNotNull("Hello Guest", helloService.hello(" "));
        assertNotNull("Hello Udin", helloService.hello("Udin"));
    }
}