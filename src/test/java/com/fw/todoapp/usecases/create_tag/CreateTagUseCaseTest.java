package com.fw.todoapp.usecases.create_tag;

import static com.fw.todoapp.constants.SystemConstants.SYSTEM;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fw.todoapp.domain.entities.Tag;
import com.fw.todoapp.repositories.TagRepository;
import java.util.Optional;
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
public class CreateTagUseCaseTest {

  private final String LABEL = "java";

  @Mock private TagRepository tagRepository;
  @InjectMocks private CreateTagUseCase createTagUseCase;

  @Test
  void whenLabelExists_returnsBadRequest() {
    when(tagRepository.findOneByLabel(LABEL)).thenReturn(Optional.of(new Tag()));
    ResponseEntity<?> responseEntity = createTagUseCase.execute(new CreateTagRequest(LABEL));
    assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(responseEntity.getBody())
        .isInstanceOfSatisfying(
            Error.class,
            error ->
                assertThat(error.getMessage()).isEqualTo("Tag with name 'java' already exists"));
    verify(tagRepository, never()).save(any());
  }

  @Test
  void whenLabelIsNew_thenSavesTagAndReturnsOk() {
    when(tagRepository.findOneByLabel(LABEL)).thenReturn(Optional.empty());
    ResponseEntity<?> response = createTagUseCase.execute(new CreateTagRequest(LABEL));
    ArgumentCaptor<Tag> captor = ArgumentCaptor.forClass(Tag.class);
    verify(tagRepository).save(captor.capture());
    Tag saved = captor.getValue();
    assertThat(saved.getLabel()).isEqualTo(LABEL);
    assertThat(saved.getCreatedBy()).isEqualTo(SYSTEM);
    assertThat(saved.getUpdatedBy()).isEqualTo(SYSTEM);
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(response.getBody()).isNotNull();
  }

  @Test
  void whenSaveFails_thenPropagatesException() {
    when(tagRepository.findOneByLabel(LABEL)).thenReturn(Optional.empty());
    when(tagRepository.save(any(Tag.class)))
        .thenThrow(new DataIntegrityViolationException("duplicate label"));
    assertThatThrownBy(() -> createTagUseCase.execute(new CreateTagRequest(LABEL)))
        .isInstanceOf(DataIntegrityViolationException.class);
  }
}
