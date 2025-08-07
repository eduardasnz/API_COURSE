package com.eduardasnz.Cours.modules.controller;

import com.eduardasnz.Cours.modules.DTO.CourseDTO;
import com.eduardasnz.Cours.modules.entities.CourseEntity;
import com.eduardasnz.Cours.modules.useCase.GetCourseUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class GetCourseController {

  @Autowired
  private GetCourseUseCase useCase;

  @GetMapping("/")
  public ResponseEntity<Object> get(@RequestParam(required = false) String name, @RequestParam(required = false) String category){
    try{
      List<CourseDTO> result = useCase.execute(name, category);
      return ResponseEntity.status(HttpStatus.OK).body(result);
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
  }
}
