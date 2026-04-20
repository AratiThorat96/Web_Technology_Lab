package com.example.employeetaskmanagement.controller;

import com.example.employeetaskmanagement.entity.Employee;
import com.example.employeetaskmanagement.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller for employee management operations.
 * Handles CRUD operations for employees.
 */
@Controller
@RequestMapping("/admin/employees")
@PreAuthorize("hasRole('ADMIN')")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * Display all employees.
     *
     * @param model the model to add attributes
     * @return the employees list view
     */
    @GetMapping
    public String listEmployees(Model model) {
        List<Employee> employees = employeeService.getAllEmployees();
        model.addAttribute("employees", employees);
        return "employees";
    }

    /**
     * Show form to add a new employee.
     *
     * @param model the model to add attributes
     * @return the add employee form view
     */
    @GetMapping("/add")
    public String showAddEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("isEdit", false);
        return "add-employee";
    }

    /**
     * Show form to edit an existing employee.
     *
     * @param id the employee ID
     * @param model the model to add attributes
     * @return the edit employee form view
     */
    @GetMapping("/edit/{id}")
    public String showEditEmployeeForm(@PathVariable Long id, Model model) {
        Employee employee = employeeService.getEmployeeById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid employee Id:" + id));
        model.addAttribute("employee", employee);
        model.addAttribute("isEdit", true);
        return "add-employee";
    }

    /**
     * Save a new or updated employee.
     *
     * @param employee the employee to save
     * @param result binding result for validation
     * @param redirectAttributes for flash attributes
     * @return redirect to employees list or back to form on error
     */
    @PostMapping("/save")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee,
                               BindingResult result,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "add-employee";
        }

        // Check if email already exists for new employees
        if (employee.getId() == null && employeeService.emailExists(employee.getEmail())) {
            result.rejectValue("email", "error.employee", "Email already exists");
            return "add-employee";
        }

        employeeService.saveEmployee(employee);
        redirectAttributes.addFlashAttribute("message", "Employee saved successfully!");
        return "redirect:/admin/employees";
    }

    /**
     * Delete an employee.
     *
     * @param id the employee ID to delete
     * @param redirectAttributes for flash attributes
     * @return redirect to employees list
     */
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        employeeService.deleteEmployee(id);
        redirectAttributes.addFlashAttribute("message", "Employee deleted successfully!");
        return "redirect:/admin/employees";
    }

    // REST API endpoints for AJAX calls
    @GetMapping("/api")
    @ResponseBody
    public List<Employee> getEmployeesApi() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public Employee getEmployeeApi(@PathVariable Long id) {
        return employeeService.getEmployeeById(id).orElse(null);
    }
}