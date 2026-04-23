package re.edu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import re.edu.model.Employee;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
    @GetMapping("employees")
    public List<Employee> getEmployees(){
        return Arrays.asList(
                new Employee(1L, "Nguyen Van A", 1000.0),
                new Employee(2L, "Nguyen Van B", 1500.0),
                new Employee(3L, "Le Thi C", 2100.0)

        );
    }
}
