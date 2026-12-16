
package taskflow.controller;

import taskflow.model.Task;
import taskflow.service.TaskService;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    private String getLoggedInEmail(HttpSession session) {
        String email = (String) session.getAttribute("loggedInUser");

        if (email == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Please login first");
        }

        return email;
    }

    @GetMapping
    public List<Task> getAllTasks(HttpSession session) {
        return taskService.getAllTasks(getLoggedInEmail(session));
    }

    @PostMapping
    public Task addTask(@RequestBody Task task, HttpSession session) {
        return taskService.addTask(task, getLoggedInEmail(session));
    }

    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable Long id,
            @RequestBody Task task,
            HttpSession session) {

        return taskService.updateTask(
                id, task, getLoggedInEmail(session));
    }

    @DeleteMapping("/{id}")
    public void deleteTask(
            @PathVariable Long id,
            HttpSession session) {

        taskService.deleteTask(id, getLoggedInEmail(session));
    }

    @PutMapping("/{id}/complete")
    public Task completeTask(
            @PathVariable Long id,
            HttpSession session) {

        return taskService.completeTask(
                id, getLoggedInEmail(session));
    }
}

