package com.eduardasnz.Cours.modules.controller;

import com.eduardasnz.Cours.modules.DTO.CourseDTO;
import com.eduardasnz.Cours.modules.exceptions.CourseNotFound;
import com.eduardasnz.Cours.modules.useCase.PatchCourseUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/course")
public class PatchCourseController {

  @Autowired
  private final PatchCourseUseCase useCase;

  public PatchCourseController(PatchCourseUseCase useCase) {
    this.useCase = useCase;
  }

  @PatchMapping("/{id}/active")
  public ResponseEntity<Object> execute(@PathVariable UUID id){
    try{
      CourseDTO updatedCourse = useCase.execute(id);
      return ResponseEntity.status(HttpStatus.OK).body(updatedCourse);
    } catch (CourseNotFound e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
  }

}
