package com.Fzl.SmartList.Controller;

import com.Fzl.SmartList.Entity.LoginDTO;
import com.Fzl.SmartList.Entity.UserDTO;
import com.Fzl.SmartList.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class UserController {
@Autowired
    private UserService userService;

@PostMapping("/createUser")
public ResponseEntity<?> createUser(@RequestBody UserDTO userDTO){
    return userService.createNewUser(userDTO);
}
@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO){
    return userService.login(loginDTO);
}
}
