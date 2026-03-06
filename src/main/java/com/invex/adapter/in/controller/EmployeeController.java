package com.invex.adapter.in.controller;

import com.invex.adapter.in.dto.CreateEmployeeRequest;
import com.invex.adapter.in.dto.EmployeeResponse;
import com.invex.adapter.in.dto.EmployeeStatusResponse;
import com.invex.adapter.in.dto.UpdateEmployeeRequest;
import com.invex.adapter.in.mapper.EmployeeInMapper;
import com.invex.domain.exception.BusinessException;
import com.invex.domain.exception.NotFoundException;
import com.invex.domain.model.Employee;
import com.invex.domain.port.in.ICreateEmployee;
import com.invex.domain.port.in.IDeleteEmployee;
import com.invex.domain.port.in.IFindEmployee;
import com.invex.domain.port.in.IUpdateEmployee;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@Validated
@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Tag(name = "Employees", description = "API de manejo de CRUD de empleados")
public class EmployeeController {

    private final ICreateEmployee createEmployee;
    private final IFindEmployee findEmployee;
    private final IDeleteEmployee deleteEmployee;
    private final IUpdateEmployee updateEmployee;

    private final EmployeeInMapper mapper;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Crear 1-n empleados por medio de una lista ")
    public ResponseEntity<List<EmployeeResponse>> create(@RequestBody List<@Valid CreateEmployeeRequest> body) {
        List<Employee> employees = createEmployee.createEmployees(
                body.stream()
                        .map(mapper::toDomain)
                        .toList()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(employees.stream()
                .map(mapper::toDtoResponse).toList());
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Obtener todos los empleados activos")
    public ResponseEntity<List<EmployeeResponse>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(findEmployee.findAllEmployees().stream()
                .map(mapper::toDtoResponse).toList());
    }

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Obtener un empleado por medio de su id")
    public ResponseEntity<EmployeeResponse> findById(@PathVariable Long id) {

        Employee employee = findEmployee.findById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found"));

        return ResponseEntity.ok(mapper.toDtoResponse(employee));
    }

    @GetMapping(path = "/search", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Obtener una lista de empleados que coindica con el filtro del nombre (aplica para apellidos)")
    public ResponseEntity<List<EmployeeResponse>> findByParam(@RequestParam String name) {

        List<EmployeeResponse> employees  = findEmployee.findByParam(name).stream().map(mapper::toDtoResponse).toList();

        return ResponseEntity.ok().body(employees);
    }

    @DeleteMapping(path="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Eliminar un empleado (soft-delete)")
    public ResponseEntity<EmployeeStatusResponse> softDelete(@PathVariable Long id) {

        Employee employee = deleteEmployee.deleteEmployee(id);

        return ResponseEntity.ok().body(mapper.toDtoStatusResponse(employee));
    }

    @PutMapping(path="/{id}", consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Actualizar un campo (o todos) de un empleado por medio del id")
    public ResponseEntity<EmployeeStatusResponse> update(@PathVariable Long id,
                                                         @Valid @RequestBody UpdateEmployeeRequest body) {

        Employee employee = mapper.toDomain(body);
        employee.setId(id);

        return ResponseEntity.ok().body(mapper.toDtoStatusResponse(updateEmployee.updateEmployee(employee)));
    }

}
