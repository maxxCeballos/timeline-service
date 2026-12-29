package com.timeline.service.users.use_case;

import com.timeline.service.users.domain.User;
import com.timeline.service.users.use_case.ports.in.UserUC;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class createUserUC implements UserUC {

    public User createUser(String username, String email, String password) {
        return new User(UUID.randomUUID(), username, email, password);
    }
}
