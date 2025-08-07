package com.eduardasnz.Cours.modules.repositories;

import com.eduardasnz.Cours.modules.entities.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CourseRepository extends JpaRepository<CourseEntity, UUID> {
  List<CourseEntity> findByNameAndCategory(String name, String category);
  List<CourseEntity> findByName(String name);
  List<CourseEntity> findByCategory(String category);
}
