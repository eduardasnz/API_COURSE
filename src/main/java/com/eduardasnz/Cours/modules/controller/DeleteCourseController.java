package com.eduardasnz.Cours.modules.controller;

import com.eduardasnz.Cours.modules.useCase.DeleteCourseUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/course")
public class DeleteCourseController {


  @Autowired
  private DeleteCourseUseCase useCase;

  @DeleteMapping("/{id}")
  public void execute(@PathVariable UUID id){
    this.useCase.execute(id);
  }
}
