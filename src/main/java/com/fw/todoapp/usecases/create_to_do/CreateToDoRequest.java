package com.fw.todoapp.usecases.create_to_do;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record CreateToDoRequest(
    @NotNull UUID tagId, @NotNull @NotBlank String task, @NotNull Integer priority) {}
