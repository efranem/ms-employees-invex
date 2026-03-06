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
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FindEmployeeServiceTest {

    @Mock
    private IEmployeeRepository repository;

    @InjectMocks
    private FindEmployeeService service;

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
    void findByIdTest() {
        when(repository.findById(1L)).thenReturn((Optional.of(employee)));

        Optional<Employee> employee = service.findById(1L);

        assertThat(employee)
                .isPresent()
                .get()
                .extracting(Employee::getFirstName)
                .isEqualTo("Jose");
    }

    @Test
    void findByAllTest() {
        when(repository.findAll()).thenReturn(List.of(employee));

        List<Employee> emp = service.findAllEmployees();

        assertThat(emp)
                .isNotNull()
                .isNotEmpty()
                .hasSize(1)
                .extracting(Employee::getFirstName)
                .containsExactly("Jose");
    }

    @Test
    void findByParamTest() {
        when(repository.findByParam("Jose")).thenReturn(List.of(employee));

        List<Employee> emp = service.findByParam("Jose");

        assertThat(emp)
                .isNotNull()
                .isNotEmpty()
                .hasSize(1)
                .extracting(Employee::getFirstName)
                .containsExactly("Jose");
    }


}
