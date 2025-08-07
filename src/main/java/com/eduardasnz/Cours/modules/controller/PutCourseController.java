package com.eduardasnz.Cours.modules.controller;

import com.eduardasnz.Cours.modules.DTO.CourseDTO;
import com.eduardasnz.Cours.modules.DTO.UpdateCourseDTO;
import com.eduardasnz.Cours.modules.exceptions.CourseNotFound;
import com.eduardasnz.Cours.modules.useCase.PutCourseUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/course")
public class PutCourseController {

  @Autowired
  private PutCourseUseCase useCase;

  @PutMapping("/{id}")
  public ResponseEntity<Object> execute(@PathVariable UUID id, @RequestBody UpdateCourseDTO dto){
    try{
      CourseDTO course = useCase.execute(id, dto.getName(), dto.getCategory());
      return ResponseEntity.status(HttpStatus.OK).body(course);
    } catch (CourseNotFound e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
  }
}
