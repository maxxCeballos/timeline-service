package com.timeline.service.users.repository;

import com.timeline.service.users.domain.User;
import com.timeline.service.users.use_case.ports.out.UserData;
import org.springframework.stereotype.Service;

@Service
public class UserRepositoryData implements UserData {

    private final UserRepository userRepository;

    public UserRepositoryData(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User persistUser(User user) {
        return userRepository.save(user);
    }
}
