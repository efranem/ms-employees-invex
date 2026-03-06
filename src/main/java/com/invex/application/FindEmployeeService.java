package com.invex.application;

import com.invex.domain.model.Employee;
import com.invex.domain.port.in.ICreateEmployee;
import com.invex.domain.port.in.IFindEmployee;
import com.invex.domain.port.out.IEmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class FindEmployeeService implements IFindEmployee {

    private final IEmployeeRepository repository;

    @Override
    public List<Employee> findAllEmployees() {
        return repository.findAll();
    }

    @Override
    public Optional<Employee> findById(long id) {
        return repository.findById(id);
    }

    @Override
    public List<Employee> findByParam(String name) {
        return repository.findByParam(name);
    }

}
