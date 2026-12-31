package com.fw.todoapp.usecases.create_tag;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTagRequest(@NotNull @NotBlank String name) {}
