package lk.ijse.sparepartssystem.dto.tm;

import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class SupplierTM {

        private String supplierId;
        private String name;
        private String email;
        private String contactNo;
        private String address;
        private String companyName;
}
