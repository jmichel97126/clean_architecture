package com.example.cleanarchdemo.infrastructure.persistence;

import com.example.cleanarchdemo.application.port.TaskRepository;
import com.example.cleanarchdemo.domain.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class InMemoryTaskRepository implements TaskRepository {

    private final List<Task> storage = new CopyOnWriteArrayList<>();

    @Override
    public Task save(Task task) {
        storage.add(task);
        return task;
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(storage);
    }
}
