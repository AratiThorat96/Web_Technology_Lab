package com.example.employeetaskmanagement.controller;

import com.example.employeetaskmanagement.entity.Employee;
import com.example.employeetaskmanagement.entity.Task;
import com.example.employeetaskmanagement.service.EmployeeService;
import com.example.employeetaskmanagement.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * Controller for task management operations.
 * Handles CRUD operations for tasks and task assignment.
 */
@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private EmployeeService employeeService;

    /**
     * Display all tasks (Admin view).
     *
     * @param model the model to add attributes
     * @return the tasks list view
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String listAllTasks(Model model) {
        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }

    /**
     * Display tasks assigned to the current employee.
     *
     * @param model the model to add attributes
     * @param authentication the current user authentication
     * @return the employee tasks view
     */
    @GetMapping("/my-tasks")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public String listMyTasks(Model model, Authentication authentication) {
        String email = authentication.getName();
        Optional<Employee> employee = employeeService.getEmployeeByEmail(email);
        if (employee.isPresent()) {
            List<Task> tasks = taskService.getTasksByEmployeeId(employee.get().getId());
            model.addAttribute("tasks", tasks);
            model.addAttribute("employee", employee.get());
        }
        return "my-tasks";
    }

    /**
     * Show form to add a new task.
     *
     * @param model the model to add attributes
     * @return the add task form view
     */
    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAddTaskForm(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("priorities", Task.Priority.values());
        model.addAttribute("statuses", Task.Status.values());
        model.addAttribute("isEdit", false);
        return "add-task";
    }

    /**
     * Show form to edit an existing task.
     *
     * @param id the task ID
     * @param model the model to add attributes
     * @return the edit task form view
     */
    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditTaskForm(@PathVariable Long id, Model model) {
        Task task = taskService.getTaskById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task Id:" + id));
        model.addAttribute("task", task);
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("priorities", Task.Priority.values());
        model.addAttribute("statuses", Task.Status.values());
        model.addAttribute("isEdit", true);
        return "add-task";
    }

    /**
     * Save a new or updated task.
     *
     * @param task the task to save
     * @param result binding result for validation
     * @param redirectAttributes for flash attributes
     * @return redirect to tasks list or back to form on error
     */
    @PostMapping("/save")
    @PreAuthorize("hasRole('ADMIN')")
    public String saveTask(@Valid @ModelAttribute("task") Task task,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "add-task";
        }

        taskService.saveTask(task);
        redirectAttributes.addFlashAttribute("message", "Task saved successfully!");
        return "redirect:/tasks";
    }

    /**
     * Assign a task to an employee.
     *
     * @param taskId the task ID
     * @param employeeId the employee ID
     * @param redirectAttributes for flash attributes
     * @return redirect to tasks list
     */
    @PostMapping("/assign")
    @PreAuthorize("hasRole('ADMIN')")
    public String assignTask(@RequestParam Long taskId,
                             @RequestParam Long employeeId,
                             RedirectAttributes redirectAttributes) {
        Task updatedTask = taskService.assignTaskToEmployee(taskId, employeeId);
        if (updatedTask != null) {
            redirectAttributes.addFlashAttribute("message", "Task assigned successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Failed to assign task!");
        }
        return "redirect:/tasks";
    }

    /**
     * Update task status (for employees).
     *
     * @param id the task ID
     * @param status the new status
     * @param redirectAttributes for flash attributes
     * @return redirect to my tasks
     */
    @PostMapping("/update-status/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public String updateTaskStatus(@PathVariable Long id,
                                   @RequestParam Task.Status status,
                                   RedirectAttributes redirectAttributes) {
        Task updatedTask = taskService.updateTaskStatus(id, status);
        if (updatedTask != null) {
            redirectAttributes.addFlashAttribute("message", "Task status updated successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Failed to update task status!");
        }
        return "redirect:/tasks/my-tasks";
    }

    /**
     * Delete a task.
     *
     * @param id the task ID to delete
     * @param redirectAttributes for flash attributes
     * @return redirect to tasks list
     */
    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteTask(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        taskService.deleteTask(id);
        redirectAttributes.addFlashAttribute("message", "Task deleted successfully!");
        return "redirect:/tasks";
    }

    // REST API endpoints
    @GetMapping("/api")
    @ResponseBody
    public List<Task> getTasksApi() {
        return taskService.getAllTasks();
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public Task getTaskApi(@PathVariable Long id) {
        return taskService.getTaskById(id).orElse(null);
    }

    @PostMapping("/api/{id}/status")
    @ResponseBody
    public Task updateTaskStatusApi(@PathVariable Long id, @RequestParam Task.Status status) {
        return taskService.updateTaskStatus(id, status);
    }
}