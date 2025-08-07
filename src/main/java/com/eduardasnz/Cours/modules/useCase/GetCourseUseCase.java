package com.eduardasnz.Cours.modules.useCase;

import com.eduardasnz.Cours.modules.DTO.CourseDTO;
import com.eduardasnz.Cours.modules.entities.CourseEntity;
import com.eduardasnz.Cours.modules.exceptions.CourseNotFound;
import com.eduardasnz.Cours.modules.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GetCourseUseCase {

  @Autowired
  private CourseRepository repository;

  public List<CourseDTO> execute(String name, String category) {
    List<CourseEntity> courses;

    if(name != null && category != null) {
      courses = this.repository.findByNameAndCategory(name, category);
    } else  if (name != null) {
      courses = this.repository.findByName(name);
    } else if (category != null){
      courses = this.repository.findByCategory(category);
    } else {
      courses = this.repository.findAll();
    }

    return courses.stream()
        .map(course -> CourseDTO.builder()
            .id(course.getId())
            .name(course.getName())
            .category(course.getCategory())
            .active(course.getActive())
            .build()).toList();
  }
}
