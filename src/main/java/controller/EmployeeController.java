package controller;

import entity.Employee;
import repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
public class EmployeeController {
	@Autowired
	private EmployeeRepository repository;
	
	@PostMapping("/save")
	public Employee saveEmployee(@RequestBody Employee employee) {
		
		return repository.save(employee);//insert into employee(name,salary) Values('John',50000);
	}
	
 @GetMapping("/getAll")
 public List<Employee> getAllEmployee(){
	 return repository.findAll();
 }
 
 @GetMapping("/getById/{id}")
 public Optional<Employee> getEmployeeById(@PathVariable int id)
 {
	 return repository.findById(id);
 }
 
 @PutMapping("/update")
 public Employee UpdateEmployee(@RequestBody Employee employee) {
	 
	 return repository.save(employee);
 }
 @DeleteMapping("delete/{id}")
 public String deleteEmployee(@PathVariable int id) {
	 repository.deleteById(id);
	 return "emplyoee data deleted succesfully";
	 
 }
}
