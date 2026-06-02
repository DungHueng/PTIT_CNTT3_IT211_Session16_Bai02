package re.session16_bai02.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import re.session16_bai02.Entity.Employee;

import java.util.List;

@RestController
public class EmployeeController {
    @GetMapping("/api/v1/employees")
    public List<Employee> getEmployees() {
        return List.of(
                new Employee("NV001", "Nguyễn Văn A", 50000.00),
                new Employee("NV002", "Trần Thị B", 30000.00),
                new Employee("NV003", "Lò Văn C", 40000.00)
        );
    }
}
