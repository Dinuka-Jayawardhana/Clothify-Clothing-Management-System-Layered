package dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class OrderDetails {
    private String orderID;
    private String productID;
    private String productName;
    private Integer qty;
    private Double unitPrice;
    private Double subTotal;
}
