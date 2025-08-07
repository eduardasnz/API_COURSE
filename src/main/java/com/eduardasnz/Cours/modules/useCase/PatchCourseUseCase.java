package com.eduardasnz.Cours.modules.useCase;

import com.eduardasnz.Cours.modules.DTO.CourseDTO;
import com.eduardasnz.Cours.modules.entities.ActiveCourse;
import com.eduardasnz.Cours.modules.entities.CourseEntity;
import com.eduardasnz.Cours.modules.exceptions.CourseNotFound;
import com.eduardasnz.Cours.modules.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PatchCourseUseCase {

  @Autowired
  private final CourseRepository repository;

  public PatchCourseUseCase(CourseRepository repository) {
    this.repository = repository;
  }

  public CourseDTO execute(UUID id){
    CourseEntity course = repository.findById(id).orElseThrow(CourseNotFound::new);

    if(course.getActive().equals(ActiveCourse.ACTIVE)) {
      course.setActive(ActiveCourse.INACTIVE);
    } else {
      course.setActive(ActiveCourse.ACTIVE);
    }

    repository.save(course);

    return CourseDTO.builder()
        .id(course.getId())
        .name(course.getName())
        .category(course.getCategory())
        .active(course.getActive())
        .build();
  }
}
