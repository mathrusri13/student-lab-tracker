package com.example.labtracker.controller;

import com.example.labtracker.model.ProjectTask;
import com.example.labtracker.service.ProjectTaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class ProjectTaskController {

    private final ProjectTaskService service;

    public ProjectTaskController(ProjectTaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProjectTask> list(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String search) {
        return service.getTasks(status, search);
    }

    @PostMapping
    public ResponseEntity<ProjectTask> create(@RequestBody ProjectTask task) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createTask(task));
    }

    @PutMapping("/{id}")
    public ProjectTask update(@PathVariable Long id, @RequestBody ProjectTask task) {
        return service.updateTask(id, task);
    }

    @PatchMapping("/{id}/status")
    public ProjectTask patchStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return service.updateStatus(id, body.get("status"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
