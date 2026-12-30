package com.timeline.service.users.use_case;

import com.timeline.service.users.domain.User;
import com.timeline.service.users.use_case.ports.in.UserUC;
import com.timeline.service.users.use_case.ports.out.UserData;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class CreateUserUC implements UserUC {

  private final UserData userData;

  public CreateUserUC(UserData userData) {
    this.userData = userData;
  }

  public User createUser(String username, String email, String password) {
    return userData.persistUser(new User(UUID.randomUUID(), username, email, password));
  }
}
