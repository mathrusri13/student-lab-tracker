package com.example.labtracker.service;

import com.example.labtracker.exception.ResourceNotFoundException;
import com.example.labtracker.model.ProjectTask;
import com.example.labtracker.repository.ProjectTaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Service
public class ProjectTaskService {

    private static final Set<String> VALID_STATUS = Set.of("PENDING", "IN_PROGRESS", "DONE");
    private final ProjectTaskRepository repo;

    public ProjectTaskService(ProjectTaskRepository repo) {
        this.repo = repo;
    }

    public List<ProjectTask> getTasks(String status, String search) {
        List<ProjectTask> tasks = (status != null && !status.isBlank() && !status.equalsIgnoreCase("ALL"))
                ? repo.findByStatusIgnoreCase(status)
                : repo.findAll();

        if (search != null && !search.isBlank()) {
            String q = search.toLowerCase();
            return tasks.stream()
                    .filter(t -> t.getStudentName().toLowerCase().contains(q)
                            || t.getModuleName().toLowerCase().contains(q))
                    .toList();
        }
        return tasks;
    }

    public ProjectTask createTask(ProjectTask task) {
        validateRequiredFields(task);
        task.setStatus(normalizeStatus(task.getStatus()));
        if (task.getDueDate() == null) {
            task.setDueDate(LocalDate.now().plusDays(3));
        }
        return repo.save(task);
    }

    public ProjectTask updateTask(Long id, ProjectTask updated) {
        ProjectTask existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        validateRequiredFields(updated);
        existing.setStudentName(updated.getStudentName().trim());
        existing.setModuleName(updated.getModuleName().trim());
        existing.setStatus(normalizeStatus(updated.getStatus()));
        existing.setDueDate(updated.getDueDate() != null ? updated.getDueDate() : existing.getDueDate());
        existing.setRemarks(updated.getRemarks());
        return repo.save(existing);
    }

    public ProjectTask updateStatus(Long id, String status) {
        ProjectTask existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        existing.setStatus(normalizeStatus(status));
        return repo.save(existing);
    }

    public void deleteTask(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Task not found with id: " + id);
        }
        repo.deleteById(id);
    }

    private void validateRequiredFields(ProjectTask task) {
        if (task.getStudentName() == null || task.getStudentName().isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }
        if (task.getModuleName() == null || task.getModuleName().isBlank()) {
            throw new IllegalArgumentException("Module name is required");
        }
    }

    private String normalizeStatus(String status) {
        String normalized = (status == null || status.isBlank()) ? "PENDING" : status.trim().toUpperCase();
        if (!VALID_STATUS.contains(normalized)) {
            throw new IllegalArgumentException("Invalid status. Allowed values: PENDING, IN_PROGRESS, DONE");
        }
        return normalized;
    }
}
