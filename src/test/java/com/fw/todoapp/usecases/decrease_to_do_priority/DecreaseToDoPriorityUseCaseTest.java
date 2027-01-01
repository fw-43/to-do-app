package com.fw.todoapp.usecases.decrease_to_do_priority;

import static com.fw.todoapp.constants.SystemConstants.OK;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fw.todoapp.domain.entities.ToDo;
import com.fw.todoapp.repositories.ToDoRepository;
import com.fw.todoapp.usecases.finish_to_do.FinishToDoRequest;
import com.github.f4b6a3.uuid.UuidCreator;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
public class DecreaseToDoPriorityUseCaseTest {

  private final UUID TO_DO_ID = UuidCreator.getTimeOrderedEpoch();
  @Mock private ToDoRepository toDoRepository;
  @InjectMocks private DecreaseToDoPriorityUseCase decreaseToDoPriorityUseCase;

  @Test
  void whenToDoIsMissing_thenReturnsBadRequest_andDoesNotSave() {
    when(toDoRepository.findById(TO_DO_ID)).thenReturn(Optional.empty());
    ResponseEntity<?> response =
        decreaseToDoPriorityUseCase.execute(new FinishToDoRequest(TO_DO_ID));
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(response.getBody())
        .isInstanceOfSatisfying(
            Error.class,
            error ->
                assertThat(error.getMessage())
                    .isEqualTo(String.format("ToDo with id %s not exists", TO_DO_ID.toString())));
    verify(toDoRepository, never()).save(any());
  }

  @ParameterizedTest
  @CsvSource({"0, 1", "1, 2", "98, 99", "99, 99"})
  void whenLowersPriorityUpTo99_andSaves_thenReturnsOk(int current, int expected) {
    ToDo toDo = new ToDo();
    toDo.setPriority(current);
    when(toDoRepository.findById(TO_DO_ID)).thenReturn(Optional.of(toDo));
    ResponseEntity<?> response =
        decreaseToDoPriorityUseCase.execute(new FinishToDoRequest(TO_DO_ID));
    assertThat(toDo.getPriority()).isEqualTo(expected);
    verify(toDoRepository).save(toDo);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isEqualTo(OK);
  }
}
