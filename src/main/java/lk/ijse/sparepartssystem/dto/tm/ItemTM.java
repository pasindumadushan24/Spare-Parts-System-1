package lk.ijse.sparepartssystem.dto.tm;

import lombok.*;




import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ItemTM {

    private String itemId;
    private String des;
    private String vehical;
    private String country;
    private String price;
    private String qoh;
}
