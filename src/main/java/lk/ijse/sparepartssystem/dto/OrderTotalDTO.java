package lk.ijse.sparepartssystem.dto;

public class OrderTotalDTO {
    private String orderId;
    private String customerId;
    private double total;

    public OrderTotalDTO(String orderId, String customerId, double total) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.total = total;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public double getTotal() {
        return total;
    }
}
