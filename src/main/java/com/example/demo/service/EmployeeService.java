package com.example.demo.service;

import com.example.demo.dto.EmployeeInputDTO;
import com.example.demo.dto.ResultDTO;

public interface EmployeeService {

    ResultDTO createEmployee(EmployeeInputDTO inputDto);
    ResultDTO getEmployee(Long id);

}
