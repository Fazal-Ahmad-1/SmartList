package com.Fzl.SmartList.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class TodoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String title;
    private LocalDate createdAt=LocalDate.now();
    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id")// foreign key
    @JsonIgnore
    private User user;
}
