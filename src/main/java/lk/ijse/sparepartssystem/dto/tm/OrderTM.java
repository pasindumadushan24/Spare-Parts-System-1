package lk.ijse.sparepartssystem.dto.tm;


import lombok.*;



@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class OrderTM {

    private String orderId;
    private String customerId;
    private String orderdate;

    public double getTotal() {
        return 0;
    }
}


