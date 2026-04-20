package com.example.employeetaskmanagement.service;

import com.example.employeetaskmanagement.entity.Employee;
import com.example.employeetaskmanagement.entity.Task;
import com.example.employeetaskmanagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Task operations.
 * Contains business logic for task management.
 */
@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private EmployeeService employeeService;

    /**
     * Get all tasks.
     *
     * @return list of all tasks
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Get task by ID.
     *
     * @param id the task ID
     * @return Optional containing the task if found
     */
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    /**
     * Get tasks assigned to an employee.
     *
     * @param employeeId the employee ID
     * @return list of tasks for the employee
     */
    public List<Task> getTasksByEmployeeId(Long employeeId) {
        return taskRepository.findByEmployeeId(employeeId);
    }

    /**
     * Get tasks by status.
     *
     * @param status the task status
     * @return list of tasks with the given status
     */
    public List<Task> getTasksByStatus(Task.Status status) {
        return taskRepository.findByStatus(status);
    }

    /**
     * Get tasks by employee and status.
     *
     * @param employeeId the employee ID
     * @param status the task status
     * @return list of tasks for the employee with the given status
     */
    public List<Task> getTasksByEmployeeAndStatus(Long employeeId, Task.Status status) {
        return taskRepository.findByEmployeeIdAndStatus(employeeId, status);
    }

    /**
     * Save or update a task.
     *
     * @param task the task to save
     * @return the saved task
     */
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    /**
     * Assign a task to an employee.
     *
     * @param taskId the task ID
     * @param employeeId the employee ID
     * @return the updated task
     */
    public Task assignTaskToEmployee(Long taskId, Long employeeId) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        Optional<Employee> employeeOpt = employeeService.getEmployeeById(employeeId);

        if (taskOpt.isPresent() && employeeOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setEmployee(employeeOpt.get());
            return taskRepository.save(task);
        }
        return null;
    }

    /**
     * Update task status.
     *
     * @param taskId the task ID
     * @param status the new status
     * @return the updated task
     */
    public Task updateTaskStatus(Long taskId, Task.Status status) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setStatus(status);
            return taskRepository.save(task);
        }
        return null;
    }

    /**
     * Delete a task by ID.
     *
     * @param id the task ID to delete
     */
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    /**
     * Get dashboard statistics.
     *
     * @return array with counts: [totalTasks, pendingTasks, inProgressTasks, completedTasks]
     */
    public long[] getDashboardStats() {
        long total = taskRepository.count();
        long pending = taskRepository.findByStatus(Task.Status.PENDING).size();
        long inProgress = taskRepository.findByStatus(Task.Status.IN_PROGRESS).size();
        long completed = taskRepository.findByStatus(Task.Status.COMPLETED).size();
        return new long[]{total, pending, inProgress, completed};
    }
}