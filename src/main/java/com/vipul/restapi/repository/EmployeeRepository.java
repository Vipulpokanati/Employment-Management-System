package com.vipul.restapi.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.vipul.restapi.data.Employee;
@Repository
@Transactional
public interface EmployeeRepository extends JpaRepository<Employee ,Long> {

	Optional<Employee> findByEmail(String email);

	List<Employee> getByDepartmentAndGender(String department, String gender);

	List<Employee> findBySalaryBetween(double minSalary, double maxSalary);

	List<Employee> getByDepartmentOrGender(String department, String gender);

	List<Employee> findBySalaryGreaterThan(double maxSalary);

	List<Employee> findBySalaryLessThan(double minSalary);

	List<Employee> findByNameContains(String name);

	long countByDepartment(String department);

	boolean existsByEmail(String email);

	void deleteByEmail(String email);

	 
}
