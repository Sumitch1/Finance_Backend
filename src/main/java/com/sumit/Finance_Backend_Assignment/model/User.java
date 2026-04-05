package com.sumit.Finance_Backend_Assignment.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
@Data
public class User {

    @Id
    private String id;

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    private Role role;

    private boolean active = true;
}