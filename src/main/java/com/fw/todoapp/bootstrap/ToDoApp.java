package com.fw.todoapp.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.fw.todoapp")
@EntityScan(basePackages = "com.fw.todoapp")
@EnableJpaRepositories(basePackages = "com.fw.todoapp")
public class ToDoApp {

  public static void main(String[] args) {
    SpringApplication.run(ToDoApp.class, args);
  }
}
