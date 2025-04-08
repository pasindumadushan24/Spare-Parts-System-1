
package lk.ijse.sparepartssystem.dto;

import lk.ijse.sparepartssystem.dto.CartDTO;
import lombok.*;


import java.sql.Date;
import java.util.ArrayList;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class OrderDTO {
    private String orderId;
//    private String itemId;
    private String customerId;
    private Date orderDate;
//    private Date totalAmount;

    private ArrayList<CartDTO> cartList;


}





