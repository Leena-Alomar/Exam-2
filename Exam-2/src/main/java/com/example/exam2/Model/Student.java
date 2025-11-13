package com.example.exam2.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {
    @NotEmpty(message = "The Student ID Cannot Be Empty")
    private String id;
    @NotEmpty(message = "The Student NAme Cannot Be Empty")
    private String name;
    @NotNull(message = "The Student Age Cannot Be Null")
    private int age;
    @NotEmpty(message = "The Student Major Cannot Be Empty")
    private String major;
}
