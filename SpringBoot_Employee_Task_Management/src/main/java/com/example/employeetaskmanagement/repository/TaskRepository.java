package com.example.employeetaskmanagement.repository;

import com.example.employeetaskmanagement.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Task entity.
 * Provides CRUD operations and custom query methods.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Find all tasks assigned to a specific employee.
     *
     * @param employeeId the ID of the employee
     * @return list of tasks assigned to the employee
     */
    List<Task> findByEmployeeId(Long employeeId);

    /**
     * Find tasks by status.
     *
     * @param status the status of the tasks
     * @return list of tasks with the given status
     */
    List<Task> findByStatus(Task.Status status);

    /**
     * Find tasks by employee and status.
     *
     * @param employeeId the ID of the employee
     * @param status the status of the tasks
     * @return list of tasks for the employee with the given status
     */
    List<Task> findByEmployeeIdAndStatus(Long employeeId, Task.Status status);
}