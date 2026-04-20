package com.example.employeetaskmanagement.service;

import com.example.employeetaskmanagement.entity.Employee;
import com.example.employeetaskmanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Employee operations.
 * Contains business logic for employee management.
 */
@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Get all employees.
     *
     * @return list of all employees
     */
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    /**
     * Get employee by ID.
     *
     * @param id the employee ID
     * @return Optional containing the employee if found
     */
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    /**
     * Get employee by email.
     *
     * @param email the employee email
     * @return Optional containing the employee if found
     */
    public Optional<Employee> getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }

    /**
     * Save or update an employee.
     * Encrypts the password before saving.
     *
     * @param employee the employee to save
     * @return the saved employee
     */
    public Employee saveEmployee(Employee employee) {
        if (employee.getPassword() != null && !employee.getPassword().startsWith("$2a$")) {
            employee.setPassword(passwordEncoder.encode(employee.getPassword()));
        }
        return employeeRepository.save(employee);
    }

    /**
     * Delete an employee by ID.
     *
     * @param id the employee ID to delete
     */
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    /**
     * Check if email already exists.
     *
     * @param email the email to check
     * @return true if exists, false otherwise
     */
    public boolean emailExists(String email) {
        return employeeRepository.existsByEmail(email);
    }
}