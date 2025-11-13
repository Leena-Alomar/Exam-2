package com.example.exam2.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Teacher {
    @NotEmpty(message = "The Teacher ID Cannot Be Empty")
    private String id;
    @NotEmpty(message = "The Teacher Name Cannot Be Empty")
    private String name;
    @NotNull(message = "The Teacher Name Cannot Be Null")
    private int salary;
}
