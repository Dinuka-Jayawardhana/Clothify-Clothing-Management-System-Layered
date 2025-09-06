package service.custom;

import dto.Account;
import dto.OrderDetails;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface OrderDetailsService extends SuperService {
    Boolean addOrderDetails(OrderDetails orderDetails) throws SQLException;
    Boolean updateOrderDetails(OrderDetails orderDetails) throws SQLException;
    Account searchOrderDetailsById(String id) throws SQLException;
    Boolean deleteOrderDetailsById(String id) throws SQLException;
    List<Account> getAllOrderDetails() throws SQLException;
}
