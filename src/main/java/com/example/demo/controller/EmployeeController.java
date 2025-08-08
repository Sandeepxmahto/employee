package com.example.demo.controller;

import com.example.demo.dto.EmployeeInputDTO;
import com.example.demo.dto.ResultDTO;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    ResultDTO createEmployee(@RequestBody EmployeeInputDTO inputDto){
        return  employeeService.createEmployee(inputDto);
    }

    @GetMapping("/{id}")
    ResultDTO getEmployeeById(@PathVariable("id") Long id){
        return employeeService.getEmployee(id);
    }
}
