package com.fw.todoapp.utils;

import static com.fw.todoapp.constants.SystemConstants.DATE_TIME_FORMATTER;
import static com.fw.todoapp.constants.SystemConstants.ZONE_JAKARTA;

import com.fw.todoapp.domain.dtos.ToDoDetailDTO;
import com.fw.todoapp.domain.dtos.ToDoListDTO;
import com.fw.todoapp.domain.entities.ToDo;
import org.springframework.stereotype.Component;

@Component
public class MapperUtil {

  public ToDoListDTO mapEntityToListDTO(ToDo toDo) {
    ToDoListDTO toDoListDTO = new ToDoListDTO();
    toDoListDTO.setId(toDo.getId());
    toDoListDTO.setCreatedAt(
        toDo.getCreatedAt().withZoneSameInstant(ZONE_JAKARTA).format(DATE_TIME_FORMATTER));
    if (toDo.getFinishedAt() != null) {
      toDoListDTO.setFinishedAt(
          toDo.getFinishedAt().withZoneSameInstant(ZONE_JAKARTA).format(DATE_TIME_FORMATTER));
    }
    toDoListDTO.setTag(toDo.getTag().getLabel());
    if (toDo.getTask().length() > 50) {
      toDoListDTO.setTask(toDo.getTask().substring(0, 47) + "...");
    } else {
      toDoListDTO.setTask(toDo.getTask());
    }
    toDoListDTO.setPriority(toDo.getPriority());
    return toDoListDTO;
  }

  public ToDoDetailDTO mapEntityToDetailDTO(ToDo toDo) {
    ToDoDetailDTO toDoDetailDTO = new ToDoDetailDTO();
    toDoDetailDTO.setTag(toDo.getTag());
    toDoDetailDTO.setTask(toDo.getTask());
    return toDoDetailDTO;
  }
}
