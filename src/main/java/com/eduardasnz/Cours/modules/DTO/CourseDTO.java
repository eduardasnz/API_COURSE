package com.eduardasnz.Cours.modules.DTO;

import com.eduardasnz.Cours.modules.entities.ActiveCourse;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class CourseDTO {

  private String name;
  private String category;
  private UUID id;
  private ActiveCourse active;
}
