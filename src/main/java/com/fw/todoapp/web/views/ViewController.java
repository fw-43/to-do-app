package com.fw.todoapp.web.views;

import com.fw.todoapp.domain.dtos.ToDoListDTO;
import com.fw.todoapp.repositories.TagRepository;
import com.fw.todoapp.repositories.ToDoRepository;
import com.fw.todoapp.utils.MapperUtil;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class ViewController {

  private MapperUtil mapperUtil;
  private final TagRepository tagRepository;
  private final ToDoRepository toDoRepository;

  public ViewController(
      MapperUtil mapperUtil, TagRepository tagRepository, ToDoRepository toDoRepository) {
    this.mapperUtil = mapperUtil;
    this.tagRepository = tagRepository;
    this.toDoRepository = toDoRepository;
  }

  @GetMapping
  public String index(Model model) {
    List<ToDoListDTO> toDoListDTOs =
        toDoRepository.findAllUnfinished().stream()
            .map(t -> mapperUtil.mapEntityToListDTO(t))
            .collect(Collectors.toList());
    toDoListDTOs.addAll(
        toDoRepository.findAllFinished().stream()
            .map(t -> mapperUtil.mapEntityToListDTO(t))
            .collect(Collectors.toList()));
    model.addAttribute("todos", toDoListDTOs);
    model.addAttribute("tags", tagRepository.findAllByOrderByLabelAsc());
    return "index";
  }
}
