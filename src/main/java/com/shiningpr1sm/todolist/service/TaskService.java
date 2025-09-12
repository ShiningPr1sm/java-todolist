package com.shiningpr1sm.todolist.service;

import com.shiningpr1sm.todolist.model.Task;
import com.shiningpr1sm.todolist.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAll() {
        return repository.findAll();
    }

    @Transactional
    public Task create(Task task) {
        if (task.getCreatedAt() == null) {
            task.setCreatedAt(java.time.LocalDateTime.now());
        }
        return repository.save(task);
    }

    @Transactional
    public Task update(Long id, Task updatedTask) {
        return repository.findById(id)
                .map(existingTask -> {
                    existingTask.updateFrom(updatedTask);
                    return repository.save(existingTask);
                })
                .orElseThrow(() -> new RuntimeException("Task with ID " + id + " not found"));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Task with ID " + id + " not found");
        }
        repository.deleteById(id);
    }

    public Optional<Task> getById(Long id) {
        return repository.findById(id);
    }
}