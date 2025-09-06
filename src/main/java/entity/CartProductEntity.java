package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CartProductEntity {
    private String productID;
    private String productName;
    private Double productUnitPrice;
    private Integer productQTY;
    private Double price;
}
