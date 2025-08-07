package com.eduardasnz.Cours.modules.useCase;

import com.eduardasnz.Cours.modules.entities.CourseEntity;
import com.eduardasnz.Cours.modules.exceptions.AlreadyExist;
import com.eduardasnz.Cours.modules.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateCourseUseCase {

  @Autowired
  private CourseRepository repository;

  public CourseEntity execute(CourseEntity entity) {
      return this.repository.save(entity);
  }
}
