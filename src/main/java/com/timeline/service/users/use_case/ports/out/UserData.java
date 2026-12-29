package com.timeline.service.users.use_case.ports.out;

import com.timeline.service.users.domain.User;

public interface UserData {
    User persistUser(User user);
}
