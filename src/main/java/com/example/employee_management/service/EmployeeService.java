package com.example.employee_management.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;
@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) {
        this.repo=repo;
    }
    public Employee addEmployee(Employee e) {
        return  repo.save(e);
}
public List<Employee> getAllEmployees() {
    return repo.findAll();
    
}
public Employee getEmployeeById(Integer id) {
   return repo.findById(id).orElseThrow(()-> new RuntimeException("Employee Not Found with id" + id ));
} 
public Employee updateEmployee(Integer id,Employee e) {
    Employee emp=getEmployeeById(id);
    emp.setName(e.getName());
    emp.setRole(e.getRole());
    emp.setSalary(e.getSalary());
    return repo.save(emp);
}
public void  deletEmployee(Integer id) {
    if(!repo.existsById(id)) {
        throw new RuntimeException("Employee not found with id " + id);
    }
    repo.deleteById(id);
}
}
