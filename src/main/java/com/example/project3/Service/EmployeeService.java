package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTO.EmployeeDTO;
import com.example.project3.Model.Employee;
import com.example.project3.Model.User;
import com.example.project3.Repository.AuthRepository;
import com.example.project3.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;


@RequiredArgsConstructor
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final AuthRepository authRepository;

    public List<Employee> findAllEmployees() {
        return employeeRepository.findAll();
    }

    public void registerEmployee(EmployeeDTO employeeDTO) {
        User user = new User(null, employeeDTO.getName(),new BCryptPasswordEncoder().encode(employeeDTO.getPassword()),employeeDTO.getName(),employeeDTO.getEmail(),"EMPLOYEE",null,null);
        Employee employee = new Employee(null,employeeDTO.getPosition(),employeeDTO.getSalary(),user);
        user.setEmployee(employee);
        authRepository.save(user);
        employeeRepository.save(employee);
    }

    public void updateUserInfoEmployee(Integer id, EmployeeDTO employeeDTO, Integer employee_id){
        Employee employee = employeeRepository.getEmployeeById(employee_id);
        if (employee == null){
            throw new ApiException("Employee not found");
        }
        Employee oldEmployee = employeeRepository.getEmployeeById(id);
        if (oldEmployee == null){
            throw new ApiException("Employee not found");
        }
        if (!Objects.equals(employee.getId(), id)){
            throw new ApiException("Unauthorized");
        }

        employeeRepository.save(employee);
    }

    public void updateEmployee(Integer id, EmployeeDTO employeeDTO){
        Employee employee = employeeRepository.getEmployeeById(id);
        if (employee == null){
            throw new ApiException("Employee not found");
        }
        employee.setPosition(employeeDTO.getPosition());
        employee.setSalary(employeeDTO.getSalary());
        employee.getUser().setUsername(employeeDTO.getName());
        employee.getUser().setPassword(employeeDTO.getPassword());
        employee.getUser().setName(employeeDTO.getName());
        employee.getUser().setEmail(employeeDTO.getEmail());
        employeeRepository.save(employee);
    }

    public void deleteEmployee(Integer id, Integer admin_id){
        User user = authRepository.findUserById(admin_id);
        if (user == null){
            throw new ApiException("Admin not found");
        }
        Employee employee = employeeRepository.getEmployeeById(id);
        if (employee == null){
            throw new ApiException("Employee not found");
        }
        employeeRepository.delete(employee);
    }
}
