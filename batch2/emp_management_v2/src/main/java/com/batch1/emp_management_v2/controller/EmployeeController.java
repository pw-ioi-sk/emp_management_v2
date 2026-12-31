package com.batch1.emp_management_v2.controller;

import com.batch1.emp_management_v2.repository.EmployeeRepository;
import com.batch1.emp_management_v2.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/employees")
    public String employees(Model model) {
        model.addAttribute("employees", employeeService.findAllEmployees());
        return "employees";
    }
}
