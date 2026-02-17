package com.example.cleanarchdemo.application.port;

import com.example.cleanarchdemo.domain.Task;

import java.util.List;

public interface TaskRepository {

    Task save(Task task);

    List<Task> findAll();
}
