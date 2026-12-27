package com.Mahy.Employee_Management.serviceImpl;

import com.Mahy.Employee_Management.entity.EmployeeEntity;
import com.Mahy.Employee_Management.repositry.EmployeeRepo;
import com.Mahy.Employee_Management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepo repo;

    @Override
    public EmployeeEntity save(EmployeeEntity emp) {
        if (emp.getEmpName().equals("Mahesh")) {
            System.out.println("Employee found..");
        }
        return null;
    }

    @Override
    public List<EmployeeEntity> getAllempData() {
       return repo.findAll();
    }

    @Override
    public Optional<EmployeeEntity> getById(long id) {
        Optional O = repo.findById(id);
        if (O.isPresent()) {
            return O;
        } else {
            System.out.println("No data is present");
            return null;
        }
    }

    @Override
    public void deletebyId(long id) {
        if(id==0){
            throw new RuntimeException(id+" employee of this id not found");
        }
         repo.deleteById(id);
    }
}
