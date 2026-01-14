package mohammadnuridin.webmvc.controller;


import mohammadnuridin.webmvc.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.SessionAttribute;

@Controller
public class UserController {

    @GetMapping(path = "/user/current")
    @ResponseBody
    @ResponseStatus(HttpStatus.OK)
    public String currentUser(@SessionAttribute(name = "user") User user) {
        return "Hello " + user.getUsername();
    }
}
