package com.invex.application;

import com.invex.domain.model.Employee;
import com.invex.domain.port.in.ICreateEmployee;
import com.invex.domain.port.in.IDeleteEmployee;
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
public class DeleteEmployeeService implements IDeleteEmployee {

    private final IEmployeeRepository repository;

    @Override
    public Employee deleteEmployee(long id) {

        return repository.softDelete(id);

    }
}
