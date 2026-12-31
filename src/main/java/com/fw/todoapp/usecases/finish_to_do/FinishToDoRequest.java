package com.fw.todoapp.usecases.finish_to_do;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record FinishToDoRequest(@NotNull UUID toDoId) {}
