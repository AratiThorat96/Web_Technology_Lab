package com.example.employeetaskmanagement.controller;

import com.example.employeetaskmanagement.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for dashboard operations.
 * Handles requests for the main dashboard view.
 */
@Controller
public class DashboardController {

    @Autowired
    private TaskService taskService;

    /**
     * Display the dashboard with statistics.
     *
     * @param model the model to add attributes
     * @param authentication the current user authentication
     * @return the dashboard view name
     */
    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        long[] stats = taskService.getDashboardStats();
        model.addAttribute("totalTasks", stats[0]);
        model.addAttribute("pendingTasks", stats[1]);
        model.addAttribute("inProgressTasks", stats[2]);
        model.addAttribute("completedTasks", stats[3]);
        model.addAttribute("user", authentication.getName());
        return "dashboard";
    }

    /**
     * Redirect root URL to dashboard.
     *
     * @return redirect to dashboard
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }
}