package com.example.demo.serviceImpl;

import com.example.demo.dto.EmployeeInputDTO;
import com.example.demo.dto.ResultDTO;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    public EmployeeRepository employeeRepository;

    @Override
    public ResultDTO createEmployee(EmployeeInputDTO inputDto) {

        if(inputDto.getName() == null || inputDto.getName().isEmpty() || inputDto.getAddress() == null
                || inputDto.getAddress().isEmpty() || inputDto.getPhone() == null || inputDto.getPhone().isEmpty()){
            return new ResultDTO(Boolean.FALSE, "Invalid Input encountered.");
        }

        Employee employee = new Employee();
        employee.setName(inputDto.getName());
        employee.setAddress(inputDto.getAddress());
        employee.setPhone(inputDto.getName());

        return new ResultDTO(Boolean.TRUE,employeeRepository.save(employee));
    }

    @Override
    public ResultDTO getEmployee(Long id) {

        if (id == null){
            return new ResultDTO(Boolean.FALSE, "Please pass a valid id.");
        }

        Employee employee = employeeRepository.findById(id).orElse(null);
        if(employee == null){
            return new ResultDTO(Boolean.FALSE, "Employee with id " + id + " does not exist.");
        }

        return new ResultDTO(Boolean.TRUE, employee);
    }
}
