package com.example.Employee.Control;

import com.example.Employee.Model.Employee;
import com.example.Employee.Service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class Controll {
    @Autowired
    Service ser;
    @PostMapping(value="/updatedinserted")
    public void stored(@RequestBody Employee emp){
        ser.store(emp);
    }

    @PostMapping(value="/inserteddata")
    public void storedAll(@RequestBody Iterable<Employee> emp){
        ser.storeAll(emp);
    }


    @GetMapping("/{emp_id}")
    public Optional<Employee> retrive(@PathVariable Integer emp_id) {
        return ser.retrive(emp_id);
    }
    @GetMapping("/retrive")
    public Iterable<Employee> recordAll(){
        return ser.retriveAll();
    }

    @PutMapping(value="/updated")
    public void uodated(@RequestBody Employee emp){
        ser.update(emp);
    }

    @DeleteMapping("/delete/{emp_id}")
    public void deleteRecord(@PathVariable Integer emp_id) {
        ser.delete(emp_id);
    }
    @DeleteMapping("/deleteAll")
    public void deleteAllRecords() {
        ser.deleteAll();
    }

}
