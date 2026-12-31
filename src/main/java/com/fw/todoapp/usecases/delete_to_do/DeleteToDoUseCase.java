package com.fw.todoapp.usecases.delete_to_do;

import static com.fw.todoapp.constants.SystemConstants.OK;

import com.fw.todoapp.domain.entities.ToDo;
import com.fw.todoapp.repositories.ToDoRepository;
import com.fw.todoapp.usecases.finish_to_do.FinishToDoRequest;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DeleteToDoUseCase {

  private final ToDoRepository toDoRepository;

  public DeleteToDoUseCase(ToDoRepository toDoRepository) {
    this.toDoRepository = toDoRepository;
  }

  public ResponseEntity<?> execute(FinishToDoRequest request) {
    Optional<ToDo> optToDo = toDoRepository.findById(request.toDoId());
    if (!optToDo.isPresent()) {
      return ResponseEntity.badRequest()
          .body(new Error(String.format("ToDo with id %s not exists", request.toDoId())));
    }
    toDoRepository.deleteById(optToDo.get().getId());
    return ResponseEntity.ok(OK);
  }
}
