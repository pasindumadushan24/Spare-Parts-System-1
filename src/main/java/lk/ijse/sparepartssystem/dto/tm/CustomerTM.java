package lk.ijse.sparepartssystem.dto.tm;

import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class CustomerTM {
    // each column need one field
    private String customerId;
    private String name;
    private String nic;
    private String email;
    private String phone;
}
