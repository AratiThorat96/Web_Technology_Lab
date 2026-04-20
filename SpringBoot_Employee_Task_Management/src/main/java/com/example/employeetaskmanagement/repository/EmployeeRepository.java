package com.example.employeetaskmanagement.repository;

import com.example.employeetaskmanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Employee entity.
 * Provides CRUD operations and custom query methods.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Find an employee by email.
     * Used for authentication and login.
     *
     * @param email the email of the employee
     * @return Optional containing the employee if found
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Check if an employee exists by email.
     *
     * @param email the email to check
     * @return true if employee exists, false otherwise
     */
    boolean existsByEmail(String email);
}