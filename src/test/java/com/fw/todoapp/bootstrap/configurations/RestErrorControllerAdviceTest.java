package com.fw.todoapp.bootstrap.configurations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class RestErrorControllerAdviceTest {

  private final String NAME_MUST_NOT_BE_BLANK = "name must not be blank";
  private final String ID_MUST_NOT_BE_NULL = "id must not be null";
  private final RestErrorControllerAdvice restErrorControllerAdvice =
      new RestErrorControllerAdvice();

  @Test
  void whenSingleMessage_returnsBadRequest() {
    ConstraintViolationException exception =
        new ConstraintViolationException(Set.of(violation(NAME_MUST_NOT_BE_BLANK)));
    ResponseEntity<?> responseEntity =
        restErrorControllerAdvice.handleConstraintViolationException(exception);
    assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(responseEntity.getBody())
        .isInstanceOfSatisfying(
            Error.class,
            error ->
                assertThat(error.getMessage())
                    .isEqualTo(String.format("[%s]", NAME_MUST_NOT_BE_BLANK)));
  }

  @Test
  void whenMultipleMessages_returnsBadRequest() {
    LinkedHashSet<ConstraintViolation<?>> violations =
        new LinkedHashSet<>(
            List.of(violation(NAME_MUST_NOT_BE_BLANK), violation(ID_MUST_NOT_BE_NULL)));
    ConstraintViolationException exception = new ConstraintViolationException(violations);
    ResponseEntity<?> responseEntity =
        restErrorControllerAdvice.handleConstraintViolationException(exception);
    assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    assertThat(responseEntity.getBody())
        .isInstanceOfSatisfying(
            Error.class,
            error ->
                assertThat(error.getMessage())
                    .contains(ID_MUST_NOT_BE_NULL, NAME_MUST_NOT_BE_BLANK));
  }

  private ConstraintViolation<?> violation(String message) {
    ConstraintViolation<?> violation = mock(ConstraintViolation.class);
    when(violation.getMessage()).thenReturn(message);
    return violation;
  }
}
