package com.eduardasnz.Cours.modules.useCase;

import com.eduardasnz.Cours.modules.DTO.CourseDTO;
import com.eduardasnz.Cours.modules.entities.CourseEntity;
import com.eduardasnz.Cours.modules.exceptions.CourseNotFound;
import com.eduardasnz.Cours.modules.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteCourseUseCase {
  @Autowired
  private CourseRepository repository;

  public void execute(UUID id) {
    CourseEntity course = repository.findById(id)
        .orElseThrow(CourseNotFound::new);

    repository.delete(course);
  }
}