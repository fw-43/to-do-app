package com.fw.todoapp.usecases.delete_to_do;

import static com.fw.todoapp.constants.SystemConstants.OK;
import static com.fw.todoapp.constants.SystemConstants.SYSTEM;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fw.todoapp.domain.entities.ToDo;
import com.fw.todoapp.repositories.ToDoRepository;
import com.fw.todoapp.usecases.finish_to_do.FinishToDoRequest;
import com.github.f4b6a3.uuid.UuidCreator;
import java.time.ZonedDateTime;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
public class DeleteToDoUseCaseTest {

  private final UUID TO_DO_ID = UuidCreator.getTimeOrderedEpoch();
  @Mock private ToDoRepository toDoRepository;
  @InjectMocks private DeleteToDoUseCase useCase;

  @Test
  void whenToDoIsMissing_thenReturnsBadRequest_andDoesNotSave() {
    when(toDoRepository.findById(TO_DO_ID)).thenReturn(Optional.empty());
    ResponseEntity<?> response = useCase.execute(new FinishToDoRequest(TO_DO_ID));
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(response.getBody())
        .isInstanceOfSatisfying(
            Error.class,
            error ->
                assertThat(error.getMessage())
                    .isEqualTo(String.format("ToDo with id %s not exists", TO_DO_ID.toString())));
    verify(toDoRepository, never()).save(any());
  }

  @Test
  void whenSoftDeletes_thenReturnsOk() {
    ToDo toDo = new ToDo();
    when(toDoRepository.findById(TO_DO_ID)).thenReturn(Optional.of(toDo));
    ZonedDateTime before = ZonedDateTime.now();
    ResponseEntity<?> response = useCase.execute(new FinishToDoRequest(TO_DO_ID));
    assertThat(toDo.getDeletedAt()).isBetween(before, ZonedDateTime.now());
    assertThat(toDo.getDeletedBy()).isEqualTo(SYSTEM);
    verify(toDoRepository).save(toDo);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isEqualTo(OK);
  }
}
