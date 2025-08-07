package com.eduardasnz.Cours.modules.exceptions;

public class CourseNotFound extends RuntimeException {
  public CourseNotFound() {
    super("Course not found.");
  }
}
