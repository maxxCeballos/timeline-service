package com.timeline.service.users.api;

import lombok.Getter;

@Getter
public class CreateUserReq {
    private String username;
    private String email;
    private String password;
}
