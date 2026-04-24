package com.test.sb.controller;


import org.springframework.web.bind.annotation.RestController;

import com.test.sb.service.UserService;
import com.test.sb.vo.User;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@Slf4j
public class UserController {
    private final UserService userService;
    @PostMapping("/join")
    public int join(@RequestBody User user) {
        int result = userService.createUser(user);
        return result;
    }
}
    
    


    

