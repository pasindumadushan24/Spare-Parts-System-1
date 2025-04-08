package lk.ijse.sparepartssystem.dto;

import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class ItemDTO {
    private String itemId;
    private String des;
    private String vehical;
    private String country;
    private String price;
    private String qoh;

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
