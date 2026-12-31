package com.fw.todoapp.usecases.update_to_do;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record UpdateToDoRequest(
    @NotNull UUID toDoId, @NotNull UUID tagId, @NotNull @NotBlank String task) {}
