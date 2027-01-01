package com.fw.todoapp.usecases.get_to_do_detail;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.fw.todoapp.domain.dtos.ToDoDetailDTO;
import com.fw.todoapp.domain.entities.ToDo;
import com.fw.todoapp.repositories.ToDoRepository;
import com.fw.todoapp.utils.MapperUtil;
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
public class GetToDoDetailUseCaseTest {

  private final UUID TO_DO_ID = UuidCreator.getTimeOrderedEpoch();
  @Mock private ToDoRepository toDoRepository;
  @Mock private MapperUtil mapperUtil;
  @InjectMocks private GetToDoDetailUseCase useCase;

  @Test
  void whenToDoIsMissing_thenReturnsBadRequest_andDoesNotMap() {
    when(toDoRepository.findById(TO_DO_ID)).thenReturn(Optional.empty());
    ResponseEntity<?> response = useCase.execute(TO_DO_ID);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(response.getBody())
        .isInstanceOfSatisfying(
            Error.class,
            error ->
                assertThat(error.getMessage())
                    .isEqualTo(String.format("ToDo with id %s not exists", TO_DO_ID.toString())));
    verifyNoInteractions(mapperUtil);
  }

  @Test
  void whenToDoExists_thenReturnsMappedDetail() {
    ToDo toDo = new ToDo();
    ToDoDetailDTO detail = mock(ToDoDetailDTO.class);
    when(toDoRepository.findById(TO_DO_ID)).thenReturn(Optional.of(toDo));
    when(mapperUtil.mapEntityToDetailDTO(toDo)).thenReturn(detail);
    ResponseEntity<?> response = useCase.execute(TO_DO_ID);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isSameAs(detail);
  }
}
