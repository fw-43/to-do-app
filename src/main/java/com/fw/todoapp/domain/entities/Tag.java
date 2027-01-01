package com.fw.todoapp.domain.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Table(name = "tag")
@Entity
public class Tag extends BaseEntity {

  @Column(name = "label", unique = true, nullable = false)
  @Size(min = 3, max = 100, message = "tag label must be between 3-100 characters long")
  @NotNull(message = "tag label must not be null")
  @NotBlank(message = "tag label must not be blank")
  private String label;

  public String getLabel() {
    return label;
  }

  public void setLabel(String label) {
    this.label = label;
  }
}
