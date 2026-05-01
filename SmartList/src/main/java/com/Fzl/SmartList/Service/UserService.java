package com.Fzl.SmartList.Service;

import com.Fzl.SmartList.Entity.LoginDTO;
import com.Fzl.SmartList.Entity.User;
import com.Fzl.SmartList.Entity.UserDTO;
import com.Fzl.SmartList.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public ResponseEntity<?> createNewUser(UserDTO userDTO){
        if(userRepository.existsByUsername(userDTO.getUsername()) && userRepository.existsByEmail(userDTO.getEmail()))
            return new ResponseEntity<>("This username && email combination already exists!",HttpStatus.BAD_REQUEST);
        User newUser=userDTO.toUser();
        newUser.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        userRepository.save(newUser);
        return new ResponseEntity<>(newUser,HttpStatus.CREATED);
    }

    public ResponseEntity<?> login(LoginDTO loginDTO) {
        User user = userRepository.findByUsername(loginDTO.getUsername());
        if (user == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        boolean passwordMatch = passwordEncoder.matches(loginDTO.getPassword(), user.getPassword());
        if (passwordMatch)
            return new ResponseEntity<>(user, HttpStatus.OK); // Return the user object here!
        else
            return new ResponseEntity<>("Incorrect Password", HttpStatus.BAD_REQUEST);
    }

}
