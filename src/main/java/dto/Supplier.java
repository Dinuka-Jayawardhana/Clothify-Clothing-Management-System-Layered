package dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Supplier {
    private String supplierID;
    private String supplierName;
    private String supplierCompany;
    private String supplierEmail;
    private String supplierPhoneNo;
    private String supplierItemDiscription;
}
