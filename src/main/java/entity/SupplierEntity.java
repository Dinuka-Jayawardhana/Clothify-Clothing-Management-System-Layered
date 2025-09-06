package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class SupplierEntity {
    private String supplierID;
    private String supplierName;
    private String supplierCompany;
    private String supplierEmail;
    private String supplierPhoneNo;
    private String supplierItemDiscription;
}
