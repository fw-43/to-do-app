package com.fw.todoapp.usecases.create_to_do;

import static com.fw.todoapp.constants.SystemConstants.OK;
import static com.fw.todoapp.constants.SystemConstants.SYSTEM;

import com.fw.todoapp.domain.entities.Tag;
import com.fw.todoapp.domain.entities.ToDo;
import com.fw.todoapp.repositories.TagRepository;
import com.fw.todoapp.repositories.ToDoRepository;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CreateToDoUseCase {

  private final TagRepository tagRepository;
  private final ToDoRepository toDoRepository;

  public CreateToDoUseCase(TagRepository tagRepository, ToDoRepository toDoRepository) {
    this.tagRepository = tagRepository;
    this.toDoRepository = toDoRepository;
  }

  public ResponseEntity<?> execute(CreateToDoRequest request) {
    Optional<Tag> optTag = tagRepository.findById(request.tagId());
    if (!optTag.isPresent()) {
      return ResponseEntity.badRequest()
          .body(new Error(String.format("Tag with id %s not exists", request.tagId())));
    }
    ToDo toDo = new ToDo();
    toDo.setCreatedBy(SYSTEM);
    toDo.setUpdatedBy(SYSTEM);
    toDo.setTag(optTag.get());
    toDo.setTask(request.task());
    toDo.setPriority(request.priority());
    toDoRepository.save(toDo);
    return ResponseEntity.ok(OK);
  }
}
