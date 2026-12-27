package com.Mahy.Employee_Management.service;

import com.Mahy.Employee_Management.entity.EmployeeEntity;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    public EmployeeEntity save(EmployeeEntity emp);

    public List<EmployeeEntity> getAllempData();

    public Optional<EmployeeEntity> getById(long id);

    public void deletebyId(long id);
}
