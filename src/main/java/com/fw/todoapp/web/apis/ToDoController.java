package com.fw.todoapp.web.apis;

import com.fw.todoapp.usecases.create_to_do.CreateToDoRequest;
import com.fw.todoapp.usecases.create_to_do.CreateToDoUseCase;
import com.fw.todoapp.usecases.decrease_to_do_priority.DecreaseToDoPriorityUseCase;
import com.fw.todoapp.usecases.delete_to_do.DeleteToDoUseCase;
import com.fw.todoapp.usecases.finish_to_do.FinishToDoRequest;
import com.fw.todoapp.usecases.finish_to_do.FinishToDoUseCase;
import com.fw.todoapp.usecases.get_to_do_detail.GetToDoDetailUseCase;
import com.fw.todoapp.usecases.increase_to_do_priority.IncreaseToDoPriorityUseCase;
import com.fw.todoapp.usecases.update_to_do.UpdateToDoRequest;
import com.fw.todoapp.usecases.update_to_do.UpdateToDoUseCase;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/todo")
public class ToDoController {

  private final CreateToDoUseCase createToDoUseCase;
  private final FinishToDoUseCase finishToDoUseCase;
  private final UpdateToDoUseCase updateToDoUseCase;
  private final GetToDoDetailUseCase getToDoDetailUseCase;
  private final DeleteToDoUseCase deleteToDoUseCase;
  private final IncreaseToDoPriorityUseCase increaseToDoPriorityUseCase;
  private final DecreaseToDoPriorityUseCase decreaseToDoPriorityUseCase;

  public ToDoController(
      CreateToDoUseCase createToDoUseCase,
      FinishToDoUseCase finishToDoUseCase,
      UpdateToDoUseCase updateToDoUseCase,
      GetToDoDetailUseCase getToDoDetailUseCase,
      DeleteToDoUseCase deleteToDoUseCase,
      IncreaseToDoPriorityUseCase increaseToDoPriorityUseCase,
      DecreaseToDoPriorityUseCase decreaseToDoPriorityUseCase) {
    this.createToDoUseCase = createToDoUseCase;
    this.finishToDoUseCase = finishToDoUseCase;
    this.updateToDoUseCase = updateToDoUseCase;
    this.getToDoDetailUseCase = getToDoDetailUseCase;
    this.deleteToDoUseCase = deleteToDoUseCase;
    this.increaseToDoPriorityUseCase = increaseToDoPriorityUseCase;
    this.decreaseToDoPriorityUseCase = decreaseToDoPriorityUseCase;
  }

  /**
   * @param request
   * @return
   */
  @PostMapping("/create")
  public ResponseEntity<?> createToDo(@RequestBody @Valid CreateToDoRequest request) {
    return createToDoUseCase.execute(request);
  }

  /**
   * @param id
   * @return
   */
  @GetMapping("/view")
  public ResponseEntity<?> viewToDo(@RequestParam UUID id) {
    return getToDoDetailUseCase.execute(id);
  }

  /**
   * @param request
   * @return
   */
  @PatchMapping("/update")
  public ResponseEntity<?> updateToDo(@RequestBody @Valid UpdateToDoRequest request) {
    return updateToDoUseCase.execute(request);
  }

  /**
   * @param request
   * @return
   */
  @PatchMapping("/finish")
  public ResponseEntity<?> finishToDo(@RequestBody @Valid FinishToDoRequest request) {
    return finishToDoUseCase.execute(request);
  }

  /**
   * @param request
   * @return
   */
  @DeleteMapping("/delete")
  public ResponseEntity<?> deleteToDo(@RequestBody @Valid FinishToDoRequest request) {
    return deleteToDoUseCase.execute(request);
  }

  /**
   * @param request
   * @return
   */
  @PatchMapping("/prio-up")
  public ResponseEntity<?> increasePriority(@RequestBody @Valid FinishToDoRequest request) {
    return increaseToDoPriorityUseCase.execute(request);
  }

  /**
   * @param request
   * @return
   */
  @PatchMapping("/prio-down")
  public ResponseEntity<?> decreasePriority(@RequestBody @Valid FinishToDoRequest request) {
    return decreaseToDoPriorityUseCase.execute(request);
  }
}
