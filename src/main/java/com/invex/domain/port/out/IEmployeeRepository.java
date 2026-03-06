package com.invex.domain.port.out;

import com.invex.domain.model.Employee;

import java.util.List;
import java.util.Optional;

public interface IEmployeeRepository {

    Employee save(Employee employee);

    List<Employee> findAll();

    Optional<Employee> findById(long id);

    Employee softDelete(long id);

    Employee update(Employee employee);

    List<Employee> findByParam(String name);

}
