package lk.ijse.sparepartssystem.dto;


import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class OrderDetailDTO {
    private String itemCode;
    private String des;
    private String size;
    private String price;
    private String qty;
    private String total;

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
