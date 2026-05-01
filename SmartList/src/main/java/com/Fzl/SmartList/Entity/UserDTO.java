package com.Fzl.SmartList.Entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class UserDTO {
    private String username;
    private String email;
    private String password;
    private LocalDate createdAt=LocalDate.now();
    public User toUser(){
        User user=new User();
        user.setEmail(this.getEmail());
        user.setUsername(this.getUsername());
        return user;
    }
}
