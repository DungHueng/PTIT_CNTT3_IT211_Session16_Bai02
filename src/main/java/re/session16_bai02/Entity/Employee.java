package re.session16_bai02.Entity;

import jakarta.persistence.Table;
import lombok.*;

@Data
@Table(name = "employee")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Employee {
    private String id;
    private String fullName;
    private Double salary;
}
