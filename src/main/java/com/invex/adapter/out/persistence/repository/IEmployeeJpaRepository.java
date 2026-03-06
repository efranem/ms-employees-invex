package com.invex.adapter.out.persistence.repository;

import com.invex.adapter.out.persistence.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IEmployeeJpaRepository extends JpaRepository<EmployeeEntity, Long> {

    @Modifying
    @Query("UPDATE EmployeeEntity e SET e.status = false WHERE e.id = :id")
    void softDelete(@Param("id") Long id);

    @Query("SELECT e FROM EmployeeEntity e WHERE e.firstName like CONCAT('%', :name, '%') " +
            "OR e.middleName like CONCAT('%', :name, '%') " +
            "OR e.lastName like CONCAT('%', :name, '%') " +
            "OR e.secondLastName like CONCAT('%', :name, '%')")
    List<EmployeeEntity> findByParam(@Param("name") String name);

}
