package com.invex.adapter.out.persistence.mapper;

import com.invex.adapter.out.persistence.entity.EmployeeEntity;
import com.invex.domain.model.Employee;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.time.LocalDate;
import java.time.Period;

@Mapper(componentModel = "spring")
public interface EmployeePersistenceMapper {

    EmployeeEntity toEntity(Employee employee);

    Employee toDomain(EmployeeEntity entity);

    @AfterMapping
    default void calculateAge(EmployeeEntity employeeEntity, @MappingTarget Employee domain) {

        if (employeeEntity.getBirthdate() != null) {
            int age = Period.between(employeeEntity.getBirthdate(), LocalDate.now()).getYears();
            domain.setAge(age);
        }
    }
}
