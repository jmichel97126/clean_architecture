package com.example.cleanarchdemo.web;

import java.util.UUID;

public record TaskResponse(UUID id, String title, boolean done) {
}
