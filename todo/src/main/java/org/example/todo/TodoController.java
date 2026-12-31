package org.example.todo;
import org.springframework.web.bind.annotation.*;


@RestController
public class TodoController {
    private final TodoRepository todoRepository;
    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @PostMapping("/todos")
    public Todo create(@RequestBody Todo todo) {
        return todoRepository.save(todo);
    }

    @GetMapping ("/todos/{id}")
    public Todo findById(@PathVariable Long id) {
        return todoRepository.findById(id).orElseThrow();
    }

    @PutMapping ("/todos/{id}")
    public Todo update(@PathVariable Long id, @RequestBody Todo request) {
        Todo todo = todoRepository.findById(id).orElseThrow();
        todo.update(request.getTodo(), request.getCompleted());
        return todoRepository.save(todo);
    }
    @DeleteMapping("/todos/{id}")
    public void delete(@PathVariable Long id) {
        todoRepository.deleteById(id);
    }
}
