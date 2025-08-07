package com.eduardasnz.Cours.modules.useCase;

import com.eduardasnz.Cours.modules.DTO.CourseDTO;
import com.eduardasnz.Cours.modules.entities.CourseEntity;
import com.eduardasnz.Cours.modules.exceptions.CourseNotFound;
import com.eduardasnz.Cours.modules.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class PutCourseUseCase {

  @Autowired
  private CourseRepository repository;

  public CourseDTO execute(UUID id, String name, String category) {
    CourseEntity course = repository.findById(id)
        .orElseThrow(CourseNotFound::new);

    course.setUpdatedAt(LocalDateTime.now());

    course.setName(name);
    course.setCategory(category);

    repository.save(course);

    return CourseDTO.builder()
        .id(course.getId())
        .name(course.getName())
        .category(course.getCategory())
        .build();
  }
}
