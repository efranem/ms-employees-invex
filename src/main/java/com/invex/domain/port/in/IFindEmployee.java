package com.invex.domain.port.in;

import com.invex.domain.model.Employee;

import java.util.List;
import java.util.Optional;

public interface IFindEmployee {

    List<Employee> findAllEmployees();

    Optional<Employee> findById(long id);

    List<Employee> findByParam(String name);

}
