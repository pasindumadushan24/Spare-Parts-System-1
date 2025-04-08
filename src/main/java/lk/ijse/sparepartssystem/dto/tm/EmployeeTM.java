package lk.ijse.sparepartssystem.dto.tm;

import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class EmployeeTM {

    private String employeeId;
    private String name;
    private String nic;
    private String email;
    private String phone;
}

