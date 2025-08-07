package com.eduardasnz.Cours.modules.exceptions;

public class AlreadyExist extends RuntimeException{
  public AlreadyExist() {
    super("Course already exist.");
  }
}
