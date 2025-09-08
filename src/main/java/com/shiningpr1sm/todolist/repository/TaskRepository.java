package com.shiningpr1sm.todolist.repository;

import com.shiningpr1sm.todolist.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}