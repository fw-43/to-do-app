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
    AND td.finishedAt IS NULL
    ORDER BY
      td.priority,
      td.tag.label,
      td.createdAt
    """)
  List<ToDo> findAllUnfinished();

  @Query(
      value =
          """
    SELECT td
    FROM ToDo td
    JOIN FETCH td.tag
    WHERE td.deletedAt IS NULL
    AND td.finishedAt IS NOT NULL
    ORDER BY
      td.tag.label,
      td.finishedAt
    """)
  List<ToDo> findAllFinished();
}
