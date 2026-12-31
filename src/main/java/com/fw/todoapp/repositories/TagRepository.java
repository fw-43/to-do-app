package com.fw.todoapp.repositories;

import com.fw.todoapp.domain.entities.Tag;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TagRepository extends JpaRepository<Tag, UUID> {

  @Query(value = "SELECT t FROM Tag t WHERE t.label = ?1")
  Optional<Tag> findOneByLabel(String label);

  List<Tag> findAllByOrderByLabelAsc();
}
