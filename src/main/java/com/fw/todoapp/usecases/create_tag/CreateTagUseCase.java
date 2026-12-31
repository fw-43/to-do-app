package com.fw.todoapp.usecases.create_tag;

import static com.fw.todoapp.constants.SystemConstants.OK;
import static com.fw.todoapp.constants.SystemConstants.SYSTEM;

import com.fw.todoapp.domain.entities.Tag;
import com.fw.todoapp.repositories.TagRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CreateTagUseCase {

  private final TagRepository tagRepository;

  public CreateTagUseCase(TagRepository tagRepository) {
    this.tagRepository = tagRepository;
  }

  public ResponseEntity<?> execute(CreateTagRequest request) {
    if (tagRepository.findOneByLabel(request.name()).isPresent()) {
      return ResponseEntity.badRequest()
          .body(new Error("Tag with name '" + request.name() + "' already exists"));
    }
    Tag tag = new Tag();
    tag.setCreatedBy(SYSTEM);
    tag.setUpdatedBy(SYSTEM);
    tag.setLabel(request.name());
    tagRepository.save(tag);
    return ResponseEntity.ok(OK);
  }
}
