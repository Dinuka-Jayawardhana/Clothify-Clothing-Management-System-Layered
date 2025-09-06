package repository.custom.Impl;

import dto.DailySales;
import entity.DailyCustomerCountEntity;
import entity.DailySalesEntity;
import entity.MonthlySalesEntity;
import entity.OrderEntity;
import repository.custom.OrderRepository;
import util.crudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderRepositoryImpl implements OrderRepository {
    @Override
    public boolean add(OrderEntity entity) throws SQLException {
        return crudUtil.execute(
                "INSERT INTO orders (order_id, date, time, total, cash, balance, no_of_products, customer_id, customer_email) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                entity.getOrderId(),
                entity.getDate(),
                entity.getTime(),
                entity.getTotal(),
                entity.getCash(),
                entity.getBalance(),
                entity.getNoOfProducts(),
                entity.getCustomerId(),
                entity.getCustomerEmail()
        );
    }

    @Override
    public boolean update(OrderEntity entity) throws SQLException {
        return false;
    }

    @Override
    public boolean deleteByID(String s) throws SQLException {
        return false;
    }

    @Override
    public OrderEntity searchById(String s) throws SQLException {
        return null;
    }

    @Override
    public List<OrderEntity> getAll() throws SQLException {
        return List.of();
    }

    @Override
    public List<DailySalesEntity> getDailySalesForYear(int year) throws SQLException {
        String query = "SELECT date, SUM(total) AS total_sales " +
                "FROM orders " +
                "WHERE YEAR(date) = ? " +
                "GROUP BY date " +
                "ORDER BY date";

        ResultSet rs = crudUtil.execute(query, year);
        List<DailySalesEntity> salesList = new ArrayList<>();

        while (rs.next()) {
            LocalDate date = rs.getDate("date").toLocalDate();
            double totalSales = rs.getDouble("total_sales");
            salesList.add(new DailySalesEntity(date, totalSales));
        }

        return salesList;
    }

    @Override
    public List<MonthlySalesEntity> getMonthlySalesForYear(int year) throws SQLException {
        String query = "SELECT MONTH(date) AS m, SUM(total) AS total_sales " +
                "FROM orders " +
                "WHERE YEAR(date) = ? " +
                "GROUP BY m " +
                "ORDER BY m";

        ResultSet rs = crudUtil.execute(query, year);
        List<MonthlySalesEntity> salesList = new ArrayList<>();

        while (rs.next()) {
            int month = rs.getInt("m");
            double totalSales = rs.getDouble("total_sales");
            salesList.add(new MonthlySalesEntity(month, totalSales));
        }

        return salesList;
    }

    @Override
    public List<DailyCustomerCountEntity> getDailyCustomerCount(int year) throws SQLException {
        String query = "SELECT date, COUNT(DISTINCT customer_id) AS customer_count " +
                "FROM orders " +
                "WHERE YEAR(date) = ? " +
                "GROUP BY date " +
                "ORDER BY date";

        ResultSet rs = crudUtil.execute(query, year);
        List<DailyCustomerCountEntity> list = new ArrayList<>();

        while (rs.next()) {
            LocalDate date = rs.getDate("date").toLocalDate();
            int count = rs.getInt("customer_count");
            list.add(new DailyCustomerCountEntity(date, count));
        }

        return list;
    }

    @Override
    public String nextOrderID() throws SQLException {
        ResultSet rs = crudUtil.execute("SELECT order_id FROM orders ORDER BY order_id DESC LIMIT 1");
        if (rs.next()) {
            String lastID = rs.getString("order_id"); // e.g. "U023"
            int numericPart = Integer.parseInt(lastID.substring(2)); // extract "023" → 23
            int nextIDNum = numericPart + 1;
            return String.format("OD%05d", nextIDNum);
        } else {
            // No records in DB, start from U001
            return "OD00001";
        }
    }
}
