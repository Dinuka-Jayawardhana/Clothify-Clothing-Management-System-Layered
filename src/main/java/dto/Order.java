package dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Order {
    private String orderId;
    private String date;
    private String time;
    private Double total;
    private Double cash;
    private Double balance;
    private Integer noOfProducts;
    private String customerId;
    private String customerEmail;
    private List<OrderDetails> orderDetails;
}
