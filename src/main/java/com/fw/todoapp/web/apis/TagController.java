package com.fw.todoapp.web.apis;

import com.fw.todoapp.usecases.create_tag.CreateTagRequest;
import com.fw.todoapp.usecases.create_tag.CreateTagUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tag")
public class TagController {

  private final CreateTagUseCase createTagUseCase;

  public TagController(CreateTagUseCase createTagUseCase) {
    this.createTagUseCase = createTagUseCase;
  }

  @PostMapping("/create")
  public ResponseEntity<?> createTag(@RequestBody @Valid CreateTagRequest request) {
    return createTagUseCase.execute(request);
  }
}
