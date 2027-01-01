package com.fw.todoapp.usecases.update_to_do;

import static com.fw.todoapp.constants.SystemConstants.OK;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import com.fw.todoapp.domain.entities.Tag;
import com.fw.todoapp.domain.entities.ToDo;
import com.fw.todoapp.repositories.TagRepository;
import com.fw.todoapp.repositories.ToDoRepository;
import com.github.f4b6a3.uuid.UuidCreator;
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
public class UpdateToDoUseCaseTest {

  private final UUID TO_DO_ID = UuidCreator.getTimeOrderedEpoch();
  private final UUID TAG_ID = UuidCreator.getTimeOrderedEpoch();
  private final UpdateToDoRequest request = new UpdateToDoRequest(TO_DO_ID, TAG_ID, "new task");
  @Mock private ToDoRepository toDoRepository;
  @Mock private TagRepository tagRepository;
  @InjectMocks private UpdateToDoUseCase useCase;

  @Test
  void whenToDoIsMissing_thenReturnsBadRequest() {
    when(toDoRepository.findById(TO_DO_ID)).thenReturn(Optional.empty());
    ResponseEntity<?> response = useCase.execute(request);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(response.getBody())
        .isInstanceOfSatisfying(
            Error.class,
            error ->
                assertThat(error.getMessage())
                    .isEqualTo(String.format("ToDo with id %s not exists", TO_DO_ID.toString())));
    verifyNoInteractions(tagRepository);
    verify(toDoRepository).findById(TO_DO_ID);
    verifyNoMoreInteractions(toDoRepository);
  }

  @Test
  void whenTagIsMissing_thenReturnsBadRequest_andDoesNotSave() {
    when(toDoRepository.findById(TO_DO_ID)).thenReturn(Optional.of(new ToDo()));
    when(tagRepository.findById(TAG_ID)).thenReturn(Optional.empty());
    ResponseEntity<?> response = useCase.execute(request);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(response.getBody())
        .isInstanceOfSatisfying(
            Error.class,
            error ->
                assertThat(error.getMessage())
                    .isEqualTo(String.format("Tag with id %s not exists", TAG_ID.toString())));
    verify(toDoRepository).findById(TO_DO_ID);
    verifyNoMoreInteractions(toDoRepository);
  }

  @Test
  void whenUpdatesTagAndTask_andSaves_thenReturnsOk() {
    ToDo toDo = new ToDo();
    toDo.setPriority(5);
    Tag tag = new Tag();
    when(toDoRepository.findById(TO_DO_ID)).thenReturn(Optional.of(toDo));
    when(tagRepository.findById(TAG_ID)).thenReturn(Optional.of(tag));
    ResponseEntity<?> response = useCase.execute(request);
    assertThat(toDo.getTag()).isSameAs(tag);
    assertThat(toDo.getTask()).isEqualTo("new task");
    assertThat(toDo.getPriority()).isEqualTo(5);
    verify(toDoRepository).save(toDo);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isEqualTo(OK);
  }
}
