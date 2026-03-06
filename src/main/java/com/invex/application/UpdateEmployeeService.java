package com.invex.application;

import com.invex.domain.model.Employee;
import com.invex.domain.port.in.IDeleteEmployee;
import com.invex.domain.port.in.IUpdateEmployee;
import com.invex.domain.port.out.IEmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UpdateEmployeeService implements IUpdateEmployee {

    private final IEmployeeRepository repository;

    @Override
    public Employee updateEmployee(Employee employee) {

        return repository.update(employee);

    }
}
