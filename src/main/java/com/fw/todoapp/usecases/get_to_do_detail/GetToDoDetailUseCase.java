package com.fw.todoapp.usecases.get_to_do_detail;

import com.fw.todoapp.domain.dtos.ToDoDetailDTO;
import com.fw.todoapp.domain.entities.ToDo;
import com.fw.todoapp.repositories.ToDoRepository;
import com.fw.todoapp.utils.MapperUtil;
import java.util.Optional;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class GetToDoDetailUseCase {

  private final ToDoRepository toDoRepository;
  private final MapperUtil mapperUtil;

  public GetToDoDetailUseCase(ToDoRepository toDoRepository, MapperUtil mapperUtil) {
    this.toDoRepository = toDoRepository;
    this.mapperUtil = mapperUtil;
  }

  public ResponseEntity<?> execute(UUID id) {
    Optional<ToDo> optToDo = toDoRepository.findById(id);
    if (!optToDo.isPresent()) {
      return ResponseEntity.badRequest()
          .body(new Error(String.format("ToDo with id %s not exists", id)));
    }
    ToDoDetailDTO toDoDetailDTO = mapperUtil.mapEntityToDetailDTO(optToDo.get());
    return ResponseEntity.ok(toDoDetailDTO);
  }
}
