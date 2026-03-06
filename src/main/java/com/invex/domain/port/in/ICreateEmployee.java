package com.invex.domain.port.in;

import com.invex.domain.model.Employee;

import java.util.List;

public interface ICreateEmployee {

    List<Employee> createEmployees(List<Employee> employee);

}
