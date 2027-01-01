package com.fw.todoapp.usecases.create_to_do;

import static com.fw.todoapp.constants.SystemConstants.SYSTEM;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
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
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
public class CreateToDoUseCaseTest {

  private final UUID TAG_ID = UuidCreator.getTimeOrderedEpoch();
  private final CreateToDoRequest request = new CreateToDoRequest(TAG_ID, "write tests", 1);
  @Mock private TagRepository tagRepository;
  @Mock private ToDoRepository toDoRepository;
  @InjectMocks private CreateToDoUseCase createToDoUseCase;

  @Test
  void whenTagIsMissing_thenReturnsBadRequest_andDoesNotSave() {
    when(tagRepository.findById(TAG_ID)).thenReturn(Optional.empty());
    ResponseEntity<?> response = createToDoUseCase.execute(request);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(response.getBody())
        .isInstanceOfSatisfying(
            Error.class,
            error ->
                assertThat(error.getMessage())
                    .isEqualTo(String.format("Tag with id %s not exists", TAG_ID.toString())));
    verifyNoInteractions(toDoRepository);
  }

  @Test
  void whenTagExists_thenSavesToDo_andReturnsOk() {
    Tag tag = new Tag();
    when(tagRepository.findById(TAG_ID)).thenReturn(Optional.of(tag));
    ResponseEntity<?> response = createToDoUseCase.execute(request);
    ArgumentCaptor<ToDo> captor = ArgumentCaptor.forClass(ToDo.class);
    verify(toDoRepository).save(captor.capture());
    ToDo saved = captor.getValue();
    assertThat(saved.getTag()).isSameAs(tag);
    assertThat(saved.getTask()).isEqualTo("write tests");
    assertThat(saved.getPriority()).isEqualTo(1);
    assertThat(saved.getCreatedBy()).isEqualTo(SYSTEM);
    assertThat(saved.getUpdatedBy()).isEqualTo(SYSTEM);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
  }

  @Test
  void whenSaveFails_thenPropagatesException() {
    when(tagRepository.findById(TAG_ID)).thenReturn(Optional.of(new Tag()));
    when(toDoRepository.save(any(ToDo.class)))
        .thenThrow(new DataIntegrityViolationException("save failed"));
    assertThatThrownBy(() -> createToDoUseCase.execute(request))
        .isInstanceOf(DataIntegrityViolationException.class);
  }
}
