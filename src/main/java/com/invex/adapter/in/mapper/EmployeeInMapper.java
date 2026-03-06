package com.invex.adapter.in.mapper;


import com.invex.adapter.in.dto.CreateEmployeeRequest;
import com.invex.adapter.in.dto.EmployeeResponse;
import com.invex.adapter.in.dto.EmployeeStatusResponse;
import com.invex.adapter.in.dto.UpdateEmployeeRequest;
import com.invex.domain.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface EmployeeInMapper {

    Employee toDomain(CreateEmployeeRequest req);

    Employee toDomain(UpdateEmployeeRequest req);

    @Mapping(target = "middleName", source = "middleName", qualifiedByName = "nullToEmpty")
    EmployeeResponse toDtoResponse(Employee domain);

    @Mapping(target = "middleName", source = "middleName", qualifiedByName = "nullToEmpty")
    EmployeeStatusResponse toDtoStatusResponse(Employee domain);


    @Named("nullToEmpty")
    static String nullToEmpty(String value) {
        return value == null ? "" : value;
    }
}
