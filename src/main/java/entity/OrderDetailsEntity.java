package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class OrderDetailsEntity {
    private String orderID;
    private String productID;
    private String productName;
    private Integer qty;
    private Double unitPrice;
    private Double subTotal;
}
