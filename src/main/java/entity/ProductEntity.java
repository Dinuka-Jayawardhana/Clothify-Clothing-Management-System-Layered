package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ProductEntity {
    private String productID;
    private String productName;
    private String productCategory;
    private Double productUnitPrice;
    private Integer productTotalUnits;
    private String productImgPath;
    private String supplierID;
}
