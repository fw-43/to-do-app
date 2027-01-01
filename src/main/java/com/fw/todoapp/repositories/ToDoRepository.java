package com.fw.todoapp.repositories;

import com.fw.todoapp.domain.entities.ToDo;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ToDoRepository extends JpaRepository<ToDo, UUID> {

  @Query(
      value =
          """
      SELECT td
      FROM ToDo td
      JOIN FETCH td.tag
      WHERE td.deletedAt IS NULL
      ORDER BY
        CASE WHEN td.finishedAt IS NULL THEN 0 ELSE 1 END,
        CASE WHEN td.finishedAt IS NULL THEN td.priority END,
        CASE WHEN td.finishedAt IS NOT NULL THEN td.tag.label END,
        td.priority,
        td.createdAt
      """)
  List<ToDo> findAll();
}
