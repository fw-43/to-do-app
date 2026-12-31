package com.fw.todoapp.usecases.update_to_do;

import static com.fw.todoapp.constants.SystemConstants.OK;

import com.fw.todoapp.domain.entities.Tag;
import com.fw.todoapp.domain.entities.ToDo;
import com.fw.todoapp.repositories.TagRepository;
import com.fw.todoapp.repositories.ToDoRepository;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UpdateToDoUseCase {

  private final ToDoRepository toDoRepository;
  private final TagRepository tagRepository;

  public UpdateToDoUseCase(ToDoRepository toDoRepository, TagRepository tagRepository) {
    this.toDoRepository = toDoRepository;
    this.tagRepository = tagRepository;
  }

  public ResponseEntity<?> execute(UpdateToDoRequest request) {
    Optional<ToDo> optToDo = toDoRepository.findById(request.toDoId());
    if (!optToDo.isPresent()) {
      return ResponseEntity.badRequest()
          .body(new Error(String.format("ToDo with id %s not exists", request.toDoId())));
    }
    Optional<Tag> optTag = tagRepository.findById(request.tagId());
    if (!optTag.isPresent()) {
      return ResponseEntity.badRequest()
          .body(new Error(String.format("Tag with id %s not exists", request.tagId())));
    }
    ToDo toDo = optToDo.get();
    toDo.setTag(optTag.get());
    toDo.setTask(request.task());
    toDoRepository.save(toDo);
    return ResponseEntity.ok(OK);
  }
}
