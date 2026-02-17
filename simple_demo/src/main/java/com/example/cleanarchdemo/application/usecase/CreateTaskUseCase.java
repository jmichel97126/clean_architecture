package com.example.cleanarchdemo.application.usecase;

import com.example.cleanarchdemo.application.port.TaskRepository;
import com.example.cleanarchdemo.domain.Task;
import org.springframework.stereotype.Service;

@Service
public class CreateTaskUseCase {

    private final TaskRepository taskRepository;

    public CreateTaskUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task execute(String title) {
        Task task = Task.create(title);
        return taskRepository.save(task);
    }
}
