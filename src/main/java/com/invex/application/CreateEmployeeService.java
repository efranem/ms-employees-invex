package com.invex.application;

import com.invex.domain.model.Employee;
import com.invex.domain.port.in.ICreateEmployee;
import com.invex.domain.port.out.IEmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CreateEmployeeService implements ICreateEmployee {

    private final IEmployeeRepository repository;

    @Transactional
    @Override
    public List<Employee> createEmployees(List<Employee> employees) {

        List<Employee> result = new ArrayList<>();

        for (Employee employee : employees) {
            employee.setCreationDate(LocalDateTime.now());
            employee.setStatus(true);
            result.add(repository.save(employee));
        }

        return result;

    }
}
