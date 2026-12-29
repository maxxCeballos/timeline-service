package com.timeline.service.users.api;

import com.timeline.service.users.domain.User;
import com.timeline.service.users.use_case.ports.in.UserUC;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserUC userUC;

    public UserController(UserUC userUC) {
        this.userUC = userUC;
    }

    @PostMapping
    public CreateUserRes createUser(@RequestBody() CreateUserReq request) {
        User userCreated = userUC.createUser(request.getUsername(), request.getEmail(), request.getPassword());
        return new CreateUserRes(userCreated.getId(), userCreated.getUsername(), userCreated.getEmail());
    }
}
