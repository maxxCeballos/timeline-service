package com.timeline.service.users.use_case.ports.in;

import com.timeline.service.users.domain.User;

public interface UserUC {
    User createUser(String username, String email, String password);
}
