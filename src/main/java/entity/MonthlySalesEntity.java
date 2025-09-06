package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class MonthlySalesEntity {
    private int month;          // 1 = January, 12 = December
    private double totalSales;
}
