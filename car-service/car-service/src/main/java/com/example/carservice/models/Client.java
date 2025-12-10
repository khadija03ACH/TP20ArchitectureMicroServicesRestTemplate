package com.example.carservice.models;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    private Long id;
    private String name;
    private Integer age;
}