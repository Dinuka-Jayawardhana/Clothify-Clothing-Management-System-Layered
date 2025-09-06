package repository.custom;

import dto.DailySales;
import entity.*;
import repository.CrudRepository;
import repository.SuperRepository;

import java.sql.SQLException;
import java.util.List;

public interface OrderRepository extends SuperRepository, CrudRepository<OrderEntity,String> {
    List<DailySalesEntity> getDailySalesForYear(int year) throws SQLException;
    List<MonthlySalesEntity> getMonthlySalesForYear(int year) throws SQLException;
    List<DailyCustomerCountEntity> getDailyCustomerCount(int year) throws SQLException;
    String nextOrderID() throws SQLException;
}
