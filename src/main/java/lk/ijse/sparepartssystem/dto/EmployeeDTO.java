package lk.ijse.sparepartssystem.dto;

import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class EmployeeDTO {
    private String employeeId;
    private String name;
    private String nic;
    private String email;
    private String phone;

//    @NoArgsConstructor
//    public CustomerDTO() {
//    }

    //    @AllArgsConstructor
//    public CustomerDTO(String customerId, String name, String nic, String email, String phone) {
//        this.customerId = customerId;
//        this.name = name;
//        this.nic = nic;
//        this.email = email;
//        this.phone = phone;
//    }
}




