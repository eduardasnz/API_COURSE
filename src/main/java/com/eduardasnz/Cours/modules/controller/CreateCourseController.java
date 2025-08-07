package com.eduardasnz.Cours.modules.controller;

import com.eduardasnz.Cours.modules.entities.CourseEntity;
import com.eduardasnz.Cours.modules.exceptions.CourseNotFound;
import com.eduardasnz.Cours.modules.useCase.CreateCourseUseCase;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/course")
public class CreateCourseController {

  @Autowired
  private CreateCourseUseCase useCase;

  @PostMapping("/")
  public ResponseEntity<Object> execute(@Valid @RequestBody CourseEntity entity) {
      try{
        var saveCourse = this.useCase.execute(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveCourse);
      } catch (CourseNotFound e) {
          return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
      }
  }
}
