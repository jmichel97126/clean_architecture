package com.example.cleanarchdemo.domain;

import java.util.UUID;

public final class Task {

    private final UUID id;
    private final String title;
    private boolean done;

    public Task(UUID id, String title, boolean done) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Le titre ne doit pas être vide");
        }
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public static Task create(String title) {
        return new Task(UUID.randomUUID(), title, false);
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }

    public void markAsDone() {
        this.done = true;
    }
}
