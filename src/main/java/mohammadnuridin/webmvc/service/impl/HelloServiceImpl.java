package mohammadnuridin.webmvc.service.impl;

import mohammadnuridin.webmvc.service.HelloService;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class HelloServiceImpl implements HelloService {

    @Override
    public String hello(String name) {
        if (Objects.isNull(name) || name.replaceAll("\\s+", "").isEmpty()){
            name = "Guest";
        }

        return "Hello " + name;
    }
}
