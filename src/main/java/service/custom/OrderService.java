package service.custom;

import dto.*;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface OrderService extends SuperService {
    Boolean addOrder(Order order) throws SQLException;
    Boolean updateOrder(Order order) throws SQLException;
    Order searchOrderById(String id) throws SQLException;
    Boolean deleteOrderById(String id) throws SQLException;
    List<Order> getAllOrder() throws SQLException;
    List<DailySales> getDailySalesForYear(int year) throws SQLException;
    List<MonthlySales> getMonthlySalesForYear(int year) throws SQLException;
    List<DailyCustomerCount> getDailyCustomerCount(int year) throws SQLException;
    String nextOrderID() throws SQLException;
}
