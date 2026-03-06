package com.invex.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class Employee {

    private Long id;

    private String firstName;
    private String middleName;
    private String lastName;
    private String secondLastName;
    private int age;
    private String gender;
    private LocalDate birthdate;
    private String job;

    private LocalDateTime creationDate;
    private boolean status;

}
