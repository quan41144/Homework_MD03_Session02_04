package com.example.__Layer_Architecture.model.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Task {
    private long id;
    private String title;
    private String description;
    private String priority;
    private long assignedTo;
}
