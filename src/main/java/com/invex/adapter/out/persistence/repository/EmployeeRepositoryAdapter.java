package com.invex.adapter.out.persistence.repository;

import com.invex.adapter.out.persistence.entity.EmployeeEntity;
import com.invex.adapter.out.persistence.mapper.EmployeePersistenceMapper;
import com.invex.domain.exception.BusinessException;
import com.invex.domain.exception.NotFoundException;
import com.invex.domain.model.Employee;
import com.invex.domain.port.out.IEmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.stereotype.Component;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class EmployeeRepositoryAdapter implements IEmployeeRepository {

    private final IEmployeeJpaRepository repository;
    private final EmployeePersistenceMapper mapper;

    @Override
    public Employee save(Employee employee) {
        EmployeeEntity entity = repository.save(mapper.toEntity(employee));

        return mapper.toDomain(entity);

    }

    @Override
    public List<Employee> findAll() {
        return repository.findAll().stream().filter(EmployeeEntity::isStatus).map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Employee> findById(long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Employee> findByParam(String param) {

        List<EmployeeEntity> employees = repository.findByParam(param);

        if (employees.isEmpty()) {
            throw new NotFoundException("Employees not found");
        }

        return employees.stream().map(mapper::toDomain).toList();
    }

    @Transactional
    @Override
    public Employee softDelete(long id) {
        EmployeeEntity employeeEntity = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Employee Not Found"));

        repository.delete(employeeEntity);

        employeeEntity.setStatus(false);

        return mapper.toDomain(employeeEntity);

    }

    @Override
    public Employee update(Employee employee) {
        EmployeeEntity employeeEntityOld = repository.findById(employee.getId())
                .orElseThrow(() -> new BusinessException("Employee Not Found"));

        EmployeeEntity saved = repository.save(EmployeeEntity.builder()
                .id(employeeEntityOld.getId())
                .firstName(employee.getFirstName() != null ? employee.getFirstName() : employeeEntityOld.getFirstName())
                .middleName(employee.getMiddleName() != null ? employee.getMiddleName() : employeeEntityOld.getMiddleName())
                .lastName(employee.getLastName() != null ? employee.getLastName() : employeeEntityOld.getLastName())
                .secondLastName(employee.getSecondLastName() != null ? employee.getSecondLastName() : employeeEntityOld.getSecondLastName())
                .gender(employee.getGender() != null ? employee.getGender() : employeeEntityOld.getGender())
                .birthdate(employee.getBirthdate() != null ? employee.getBirthdate() : employeeEntityOld.getBirthdate())
                .job(employee.getJob() != null ? employee.getJob() : employeeEntityOld.getJob())
                .creationDate(employeeEntityOld.getCreationDate())
                .status(employee.isStatus() || employeeEntityOld.isStatus())
                .build());

        return mapper.toDomain(saved);

    }

}
