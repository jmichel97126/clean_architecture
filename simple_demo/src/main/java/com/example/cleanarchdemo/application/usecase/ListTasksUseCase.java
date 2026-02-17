package com.example.cleanarchdemo.application.usecase;

import com.example.cleanarchdemo.application.port.TaskRepository;
import com.example.cleanarchdemo.domain.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListTasksUseCase {

    private final TaskRepository taskRepository;

    public ListTasksUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> execute() {
        return taskRepository.findAll();
    }
}
