package com.fintouch.Restaurant.Management.System.controller;

import com.fintouch.Restaurant.Management.System.Service.UserService;
import com.fintouch.Restaurant.Management.System.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;



    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/profile")
    public ResponseEntity<User> findByJwtToken(@RequestHeader("Authorization") String jwt) throws Exception {

        User user=userService.findUserByJwtToken(jwt);
        return  new ResponseEntity<>(user, HttpStatus.OK);

    }
}
