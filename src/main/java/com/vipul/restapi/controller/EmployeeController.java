package com.vipul.restapi.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PatchExchange;

import com.vipul.restapi.data.Employee;
import com.vipul.restapi.data.ResponseError;
import com.vipul.restapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeService employeeService;

	@PostMapping("/saveemployee")
	public ResponseEntity<EntityModel<Employee>> saveEmployee(@Valid @RequestBody Employee employee) {
		Employee emp = employeeService.saveEmployee(employee);
		EntityModel<Employee> entityModel = EntityModel.of(emp);
		
		//GET
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getById(emp.getId())).withRel("GetByID"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getByEmail(emp.getEmail())).withRel("GetByEmail"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).findByDeptAndGender(emp.getDepartment(),emp.getGender())).withRel("FindByDeptAndGender"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).findByDepartmentOrGender(emp.getDepartment(),emp.getGender())).withRel("FindByDeptORGender"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getSalaryBetween(emp.getSalary(),emp.getSalary())).withRel("GetSalaryBetween"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).maxSalaryEmployees(emp.getSalary())).withRel("ListOfEmployeesWithSalariesGreaterThan"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).minSalaryEmployees(emp.getSalary())).withRel("ListOfEmployeesWithSalariesLesserThan"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).findByNameContaining(emp.getName())).withRel("FindNameConatining"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).countByDepartment(emp.getDepartment())).withRel("CountDepartments"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).existByEmail(emp.getEmail())).withRel("ExistsByEmail"));
		
		//DELETE
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).deleteEmployeeById(emp.getId())).withRel("Delete"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).deleteEmployeeByEmail(emp.getEmail())).withRel("DeleteByEmail"));
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).deleteAllEmployees()).withRel("Delete All"));
		
		//PUT
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).updateEmployee(emp.getId(), new Employee())).withRel("put "));
		
		//PATCH
		entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).patchEmployee(emp.getId(), new HashMap<>())).withRel("patch"));
		
		return ResponseEntity.status(HttpStatus.CREATED).header("info", "data saved successfully").body(entityModel);
	}

	@PostMapping("/saveemployees")
	public ResponseEntity<List<Employee>> saveEmployees(@Valid @RequestBody List<Employee> employees) {
		List<Employee> emps = employeeService.saveEmployees(employees);
		return ResponseEntity.status(HttpStatus.CREATED).header("info", "data saved successfully").body(emps);
	}

	@GetMapping("/getbyemail/{email}")
	public ResponseEntity<?> getByEmail(@PathVariable String email) {
		Optional<Employee> emp = employeeService.getByEmail(email);
		if (emp.isPresent()) {
			Employee employee = emp.get();
			return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employee);
		} else {
			ResponseError responseError = new ResponseError();
			responseError.setStatusCode(HttpStatus.NOT_FOUND.value());
			responseError.setError("Employee not found");
			responseError.setTimescape(LocalDateTime.now());

			return ResponseEntity.status(HttpStatus.NOT_FOUND).header("info", "data not found with this" + email)
					.body(responseError);
		}
	}

	@GetMapping("/getbyId/{id}")
	public ResponseEntity<?> getById(@PathVariable long id) {
		Optional<Employee> emp = employeeService.getById(id);
		if (emp.isPresent()) {
			Employee employee = emp.get();
			return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employee);
		} else {
			ResponseError responseError = new ResponseError();
			responseError.setStatusCode(HttpStatus.NOT_FOUND.value());
			responseError.setError("Employee not found");
			responseError.setTimescape(LocalDateTime.now());

			return ResponseEntity.status(HttpStatus.NOT_FOUND).header("info", "data not found with this " + id)
					.body(responseError);
		}
	}

	@GetMapping("/getbyDeptartmentAndGender")
	public ResponseEntity<List<Employee>> findByDeptAndGender(@RequestParam String department,
			@RequestParam String gender) {
		List<Employee> employee = employeeService.findByDeptAndGender(department, gender);
		return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employee);

	}

	@GetMapping("/getsalarybetween")
	public ResponseEntity<List<Employee>> getSalaryBetween(@RequestParam double minSalary,
			@RequestParam double maxSalary) {
		List<Employee> employees = employeeService.getSalaryBetween(minSalary, maxSalary);
		return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employees);

	}

	@GetMapping("/getbyDepartmentOrGender")
	public ResponseEntity<List<Employee>> findByDepartmentOrGender(@RequestParam String department,
			@RequestParam String gender) {
		List<Employee> employee = employeeService.findByDepartmentOrGender(department, gender);
		return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employee);
	}

	@GetMapping("maxSalaryEmployees")
	public ResponseEntity<List<Employee>> maxSalaryEmployees(@RequestParam double maxSalary) {
		List<Employee> employees = employeeService.maxSalaryEmployees(maxSalary);
		return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employees);

	}

	@GetMapping("minSalaryEmployees")
	public ResponseEntity<List<Employee>> minSalaryEmployees(@RequestParam double minSalary) {
		List<Employee> employees = employeeService.minSalaryEmployees(minSalary);
		return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employees);

	}

	@GetMapping("nameContains")
	public ResponseEntity<List<Employee>> findByNameContaining(@RequestParam String name) {
		List<Employee> employees = employeeService.findByNameCointaining(name);
		return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employees);
	}

	@GetMapping("/countdepartment")
	public ResponseEntity<Long> countByDepartment(@RequestParam String department) {
		long employee = employeeService.countByDepartment(department);
		return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employee);
	}

	@GetMapping("/existingEmail")
	public ResponseEntity<Boolean> existByEmail(@RequestParam String email) {
		boolean employee = employeeService.existByEmail(email);
		return ResponseEntity.status(HttpStatus.OK).header("info", "data retrieved successfully...").body(employee);
	}

	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<?> deleteEmployeeById(@PathVariable long id) {
		boolean status = employeeService.deleteEmployeeById(id);
		if (status) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).header("info", "data deleted successfully...").build();
		} else {
			ResponseError responseError = new ResponseError();
			responseError.setStatusCode(HttpStatus.NOT_FOUND.value());
			responseError.setError("Employee not found");
			responseError.setTimescape(LocalDateTime.now());

			return ResponseEntity.status(HttpStatus.NOT_FOUND).header("info", "data not found ").body(responseError);
		}
	}

	@DeleteMapping("/deleteByEmail/{email}")
	public ResponseEntity<?> deleteEmployeeByEmail(@PathVariable String email) {
		boolean status = employeeService.deleteEmployeeByEmail(email);
		if (status) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).header("info", "data deleted successfully...").build();
		} else {
			ResponseError responseError = new ResponseError();
			responseError.setStatusCode(HttpStatus.NOT_FOUND.value());
			responseError.setError("Employee not found");
			responseError.setTimescape(LocalDateTime.now());

			return ResponseEntity.status(HttpStatus.NOT_FOUND).header("info", "data not found ").body(responseError);
		}
	}

	@PutMapping("updateEmployee/{id}")
	public ResponseEntity<?> updateEmployee(@PathVariable long id, @RequestBody Employee newEmployee) {
		Optional<Employee> Optionalemp = employeeService.updateEmployee(id, newEmployee);
		if (Optionalemp.isPresent()) {
			Employee emp = Optionalemp.get();
			return ResponseEntity.status(HttpStatus.OK).header("info", "data updated successfully...").body(emp);
		} else {
			ResponseError responseError = new ResponseError();
			responseError.setStatusCode(HttpStatus.NOT_FOUND.value());
			responseError.setError("Employee not found");
			responseError.setTimescape(LocalDateTime.now());

			return ResponseEntity.status(HttpStatus.NOT_FOUND).header("info", "data not found ").body(responseError);
		}
	}

	@DeleteMapping("/deleteByAll")
	public ResponseEntity<?> deleteAllEmployees() {
		boolean status = employeeService.deleteAllEmployees();
		if (status) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).header("info", "data deleted successfully...").build();
		} else {
			ResponseError responseError = new ResponseError();
			responseError.setStatusCode(HttpStatus.NOT_FOUND.value());
			responseError.setError("Employee not found");
			responseError.setTimescape(LocalDateTime.now());

			return ResponseEntity.status(HttpStatus.NOT_FOUND).header("info", "data not found ").body(responseError);
		}
	}

	@PatchMapping("/patchEmployee/{id}")
	public ResponseEntity<?> patchEmployee(@PathVariable long id, @RequestBody Map<String, Object> updates) {
		Optional<Employee> optionalEmp = employeeService.patchEmployee(id, updates);
		if (optionalEmp.isPresent()) {
			Employee updatedemp = optionalEmp.get();
			return ResponseEntity.status(HttpStatus.OK).header("info", "data updated successfully...").body(updatedemp);
		} else {
			ResponseError responseError = new ResponseError();
			responseError.setStatusCode(HttpStatus.NOT_FOUND.value());
			responseError.setError("Employee not found");
			responseError.setTimescape(LocalDateTime.now());

			return ResponseEntity.status(HttpStatus.NOT_FOUND).header("info", "data not found ").body(responseError);
		}
	}
}