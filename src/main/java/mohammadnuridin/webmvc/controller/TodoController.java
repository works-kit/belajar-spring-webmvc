package mohammadnuridin.webmvc.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashSet;
import java.util.Set;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final Set<String> todos = new LinkedHashSet<>();

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public Set<String> addTodo(@RequestParam String todo) {
        todos.add(todo);
        return todos;
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public Set<String> getTodos() {
        return todos;
    }
}

