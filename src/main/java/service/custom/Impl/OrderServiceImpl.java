package service.custom.Impl;

import dto.DailyCustomerCount;
import dto.DailySales;
import dto.MonthlySales;
import dto.Order;
import entity.*;
import org.modelmapper.ModelMapper;
import repository.DaoFactory;
import repository.custom.AccountRepository;
import repository.custom.OrderRepository;
import service.custom.OrderService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    OrderRepository orderRepository= DaoFactory.getInstance().getRepositoryType(RepositoryType.ORDER);

    @Override
    public Boolean addOrder(Order order) throws SQLException {
        OrderEntity entity = new ModelMapper().map(order, OrderEntity.class);
        return orderRepository.add(entity);
    }

    @Override
    public Boolean updateOrder(Order order) throws SQLException {
        return null;
    }

    @Override
    public Order searchOrderById(String id) throws SQLException {
        return null;
    }

    @Override
    public Boolean deleteOrderById(String id) throws SQLException {
        return null;
    }

    @Override
    public List<Order> getAllOrder() throws SQLException {
        return List.of();
    }

    @Override
    public List<DailySales> getDailySalesForYear(int year) throws SQLException {
        List<DailySalesEntity> entities = orderRepository.getDailySalesForYear(year);

        List<DailySales> dtoList = new ArrayList<>();
        for (DailySalesEntity e : entities) {
            dtoList.add(new DailySales(e.getDate(), e.getTotalSales()));
        }
        return dtoList;
    }

    @Override
    public List<MonthlySales> getMonthlySalesForYear(int year) throws SQLException {
        List<MonthlySalesEntity> entities = orderRepository.getMonthlySalesForYear(year);

        List<MonthlySales> dtoList = new ArrayList<>();
        for (MonthlySalesEntity e : entities) {
            dtoList.add(new MonthlySales(e.getMonth(), e.getTotalSales()));
        }
        return dtoList;
    }

    @Override
    public List<DailyCustomerCount> getDailyCustomerCount(int year) throws SQLException {
        List<DailyCustomerCountEntity> entities = orderRepository.getDailyCustomerCount(year);
        List<DailyCustomerCount> dtoList = new ArrayList<>();

        for (DailyCustomerCountEntity entity : entities) {
            dtoList.add(new DailyCustomerCount(entity.getDate(), entity.getCustomerCount()));
        }

        return dtoList;
    }

    @Override
    public String nextOrderID() throws SQLException {
        return orderRepository.nextOrderID();
    }
}
