package com.sgic.sample.dtos;

import lombok.Data;

@Data
public class StudentRequest {
    private  String firstName;
    private String lastName;
    private String email;
    private  Integer age;
}
