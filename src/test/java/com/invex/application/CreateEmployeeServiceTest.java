package com.invex.application;

import com.invex.domain.model.Employee;
import com.invex.domain.port.out.IEmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CreateEmployeeServiceTest {

    @Mock
    private IEmployeeRepository repository;

    @InjectMocks
    private CreateEmployeeService service;

    private Employee employee;

    @BeforeEach
    void setUp() {
        employee = Employee.builder()
                .id(1L)
                .firstName("Jose")
                .lastName("Jimenez")
                .build();
    }

    @Test
    void createTest() {
        when(repository.save(any())).thenReturn((employee));

        List<Employee> employeeList = service.createEmployees(List.of(employee));

        assertThat(employeeList)
                .isNotNull()
                .isNotEmpty()
                .hasSize(1);
    }
    


}
