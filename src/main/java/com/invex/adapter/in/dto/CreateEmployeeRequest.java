package com.invex.adapter.in.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.time.LocalDate;

@Getter
@Setter
public class CreateEmployeeRequest {

    @NotBlank
    @NotNull
    private String firstName;
    private String middleName;
    @NotBlank
    @NotNull
    private String lastName;
    @NotBlank
    @NotNull
    private String secondLastName;
    @NotBlank
    @NotNull
    @Pattern(
            regexp = "male|female",
            message = "must be 'male' or 'female'"
    )
    private String gender;
    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthdate;
    @NotBlank
    @NotNull
    private String job;


}
