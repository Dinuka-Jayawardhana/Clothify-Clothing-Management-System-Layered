package repository.custom.Impl;

import entity.OrderDetailsEntity;
import repository.custom.OrderDetailsRepository;
import util.crudUtil;

import java.sql.SQLException;
import java.util.List;

public class OrderDetailsRepositoryImpl implements OrderDetailsRepository {
    @Override
    public boolean add(OrderDetailsEntity entity) throws SQLException {
        return crudUtil.execute(
                "INSERT INTO order_details (order_id, product_id, product_name, qty, unit_price, sub_total) VALUES (?, ?, ?, ?, ?, ?)",
                entity.getOrderID(),
                entity.getProductID(),
                entity.getProductName(),
                entity.getQty(),
                entity.getUnitPrice(),
                entity.getSubTotal()
        );
    }

    @Override
    public boolean update(OrderDetailsEntity entity) throws SQLException {
        return crudUtil.execute(
                "UPDATE products SET total_units = total_units - ? WHERE product_id = ?",
                entity.getQty(),
                entity.getProductID()
        );
    }

    @Override
    public boolean deleteByID(String s) throws SQLException {
        return false;
    }

    @Override
    public OrderDetailsEntity searchById(String s) throws SQLException {
        return null;
    }

    @Override
    public List<OrderDetailsEntity> getAll() throws SQLException {
        return List.of();
    }
}
