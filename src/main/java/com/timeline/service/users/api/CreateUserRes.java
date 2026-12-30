package com.timeline.service.users.api;

import java.util.UUID;
import lombok.Getter;

@Getter
public class CreateUserRes {
  private UUID id;
  private String username;
  private String email;

  public CreateUserRes(UUID id, String username, String email) {
    this.id = id;
    this.username = username;
    this.email = email;
  }
}
