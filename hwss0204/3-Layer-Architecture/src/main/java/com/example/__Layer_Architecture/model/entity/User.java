package com.example.__Layer_Architecture.model.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class User {
    private long id;
    private String username;
    private String email;
    private String role;
}
