package com.invex.adapter.in.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.time.LocalDate;

@Getter
@Setter
public class UpdateEmployeeRequest {

    @Pattern(regexp = ".+", message = "firstName must not be blank")
    private String firstName;
    @Pattern(regexp = ".+", message = "firstName must not be blank")
    private String middleName;
    @Pattern(regexp = ".+", message = "firstName must not be blank")
    private String lastName;
    @Pattern(regexp = ".+", message = "firstName must not be blank")
    private String secondLastName;
    @Pattern(regexp = ".+", message = "firstName must not be blank")
    @Pattern(
            regexp = "^(male|female)$",
            message = "must be 'male' or 'female'"
    )
    private String gender;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthdate;
    @Pattern(regexp = ".+", message = "firstName must not be blank")
    private String job;


}
