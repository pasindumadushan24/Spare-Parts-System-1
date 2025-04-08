package lk.ijse.sparepartssystem.dto;



import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString

public class CartDTO {
    private String orderId;
    private String itemId;
    private int qty;
    private double unitPrice;
    private double total;

}

