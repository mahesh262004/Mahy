package com.Mahy.Employee_Management.controller;

import com.Mahy.Employee_Management.entity.EmployeeEntity;
import com.Mahy.Employee_Management.repositry.EmployeeRepo;
import com.Mahy.Employee_Management.serviceImpl.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeRepo repo;

    @Autowired
    EmployeeServiceImpl e;

    @GetMapping("/get")
    public List<EmployeeEntity> getAll() {
        return e.getAllempData();
    }

    @PostMapping("/save")
    public EmployeeEntity storedata(@RequestBody EmployeeEntity emp){
        e.save(emp);
        System.out.println(emp.getEmpId());
        System.out.println(emp.getEmpName());
        System.out.println(emp.getMobNum());
        repo.save(emp);
        return emp;
    }

    @GetMapping("/getbyId/{id}")
    public Optional<EmployeeEntity> getById(@PathVariable long id){
        return e.getById(id);
    }

    @DeleteMapping("/delete")
    public String Delete(@RequestParam long id){
         e.deletebyId(id);
         return "employee with this id : "+id+" was deleted successFully!!";
    }
}
