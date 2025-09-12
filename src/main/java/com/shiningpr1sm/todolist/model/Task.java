package com.shiningpr1sm.todolist.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private boolean completed = false;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.createdAt = LocalDateTime.now();
        this.completed = false;
    }

    public void updateFrom(Task other) {
        if (other.getTitle() != null) {
            this.setTitle(other.getTitle());
        }
        if (other.getDescription() != null) {
            this.setDescription(other.getDescription());
        }
        this.setCompleted(other.isCompleted());
    }
}