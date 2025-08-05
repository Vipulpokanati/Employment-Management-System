package com.vipul.restapi.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vipul.restapi.data.Employee;
import com.vipul.restapi.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository employeeRepository;
	
	private static final List<String> ALLOWED_DEPARTMENTS=List.of("HR","Manager","IT","Support");
	public void validateDepartment(String department) {
		if(!ALLOWED_DEPARTMENTS.contains(department)) {
			throw new IllegalArgumentException("Inavid department..Allowed values: HR,IT,Support,Manager");
		}
	}
	
	public Employee saveEmployee(Employee employee) {
		validateDepartment(employee.getDepartment());
		return employeeRepository.save(employee);
		
	}
	public List<Employee> saveEmployees(List<Employee> employee) {
		return employeeRepository.saveAll(employee);
	}
	public Optional<Employee> getByEmail(String email) {
		return employeeRepository.findByEmail(email);
		
	}
	public Optional<Employee> getById(long id) {
		return employeeRepository.findById(id);
		
	}
	public List<Employee> findByDeptAndGender(String department, String gender) {
		
		return employeeRepository.getByDepartmentAndGender(department,gender);
	}
	public List<Employee> getSalaryBetween(double minSalary,double maxSalary) {
		
		return employeeRepository.findBySalaryBetween(minSalary,maxSalary);
	}
	public List<Employee> findByDepartmentOrGender(String department, String gender) {
		
		return employeeRepository.getByDepartmentOrGender(department,gender);
	}
	public List<Employee> maxSalaryEmployees(double maxSalary) {
		
		return employeeRepository.findBySalaryGreaterThan(maxSalary);
	}
	public List<Employee> minSalaryEmployees(double minSalary) {
		
		return employeeRepository.findBySalaryLessThan(minSalary);
	}
	public List<Employee> findByNameCointaining(String name) {
		
		return employeeRepository.findByNameContains(name);
	}
	public long countByDepartment(String department) {
		
		return employeeRepository.countByDepartment(department);
	}
	public boolean existByEmail(String email) {
		
		return employeeRepository.existsByEmail(email);
	}
	public boolean deleteEmployeeById(long id) {
		boolean status=employeeRepository.existsById(id);
		if(status) {
			employeeRepository.deleteById(id);
			return true;
		}
		else {
			return false;
		}
	}
	
	  public boolean deleteEmployeeByEmail(String email) {
	  
	  boolean status=employeeRepository.existsByEmail(email); if(status) {
	  employeeRepository.deleteByEmail(email); return true; } else { return false;
	  } }
	 
	public Optional<Employee> updateEmployee(long id, Employee newEmployee) {
		Optional<Employee> status =employeeRepository.findById(id);
		if(status.isPresent()) {
			Employee emps=status.get();
			emps.setName(newEmployee.getName());
			emps.setGender(newEmployee.getGender());
			emps.setSalary(newEmployee.getSalary());
			emps.setEmail(newEmployee.getEmail());
			emps.setDepartment(newEmployee.getDepartment());
			Employee emp=employeeRepository.save(emps);
			return Optional.of(emp);
		}
		else {
			return Optional.empty();
		}
	}
	public boolean deleteAllEmployees() {
		long status=employeeRepository.count();
		if(status>0) {
			employeeRepository.deleteAll();
			return true;
		}
		else {
			return false;
		}
	}
	public Optional<Employee> patchEmployee(long id, Map<String,Object> updates) {
		Optional<Employee>emp=employeeRepository.findById(id);
		Employee existingEmp=emp.get();
		if(emp.isPresent()) {
		updates.forEach((key,value)->{
			switch (key) {
			case "name":
				existingEmp.setName((String)value);
				break;
			case "gender":
				existingEmp.setGender((String)value);
				break;
			case "email":
				existingEmp.setEmail((String)value);
				break;
			case "salary":
				existingEmp.setSalary((Double)value);
				break;
			case "department":
				existingEmp.setDepartment((String)value);
				break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + key);
			}
				
		});
		Employee employee=employeeRepository.save(existingEmp);
		return Optional.of(employee);
		}
		else {
			return Optional.empty();
		}
	}
	
	}

