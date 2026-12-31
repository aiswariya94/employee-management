package com.example.employee_management.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.employee_management.service.EmployeeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.employee_management.entity.Employee;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RequestMapping("/employees")
@RestController
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service) {
        this.service=service;
    }
    @PostMapping
    public Employee add(@RequestBody Employee e) {
        return service.addEmployee(e);
    }
    @GetMapping
    public List<Employee> getAll() {
        return (service.getAllEmployees());
    }
    @PutMapping("/{id}")
    public Employee update(@PathVariable Integer id, @RequestBody Employee e) {
     return service.updateEmployee(id,e);
    }
    @GetMapping("/{id}")
    public Employee getOne(@PathVariable Integer id) {
        return service.getEmployeeById(id);
    }
    @DeleteMapping("/{id}") 
    public void delete(@PathVariable Integer id) {
         service.deletEmployee(id);
    }
}
