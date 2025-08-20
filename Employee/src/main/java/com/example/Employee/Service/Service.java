package com.example.Employee.Service;

import com.example.Employee.Model.Employee;
import com.example.Employee.Repository.Repositorry;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@org.springframework.stereotype.Service
public class Service {
    @Autowired
    Repositorry repo;
    public void store(Employee emp){
        repo.save(emp);
    }

    public void storeAll(Iterable<Employee> emp){
        repo.saveAll(emp);
    }

    public Optional<Employee> retrive(Integer emp_id){
        return repo.findById(emp_id);
    }

    public Iterable<Employee> retriveAll(){
        return repo.findAll();
    }

    public void update(Employee emp){
        repo.save(emp);
    }

    public void delete(Integer emp_id) {
        repo.deleteById(emp_id);
    }
    public void deleteAll() {
        repo.deleteAll();
    }

}
