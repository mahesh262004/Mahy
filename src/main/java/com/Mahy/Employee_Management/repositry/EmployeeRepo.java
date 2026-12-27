package com.Mahy.Employee_Management.repositry;

import com.Mahy.Employee_Management.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeEntity,Long> {
    public EmployeeEntity save(EmployeeEntity emp);
}
