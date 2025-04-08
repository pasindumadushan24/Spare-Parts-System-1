package lk.ijse.sparepartssystem.dto;

import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class SupplierDTO {
    private String supplierId;
    private String name;
    private String email;
    private String contactNo;
    private String address;
    private String companyName;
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




