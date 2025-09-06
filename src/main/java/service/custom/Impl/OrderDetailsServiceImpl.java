package service.custom.Impl;

import dto.Account;
import dto.OrderDetails;
import entity.AccountEntity;
import entity.OrderDetailsEntity;
import org.modelmapper.ModelMapper;
import repository.DaoFactory;
import repository.custom.AccountRepository;
import repository.custom.OrderDetailsRepository;
import service.custom.OrderDetailsService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.List;

public class OrderDetailsServiceImpl implements OrderDetailsService {

    OrderDetailsRepository orderDetailsRepository= DaoFactory.getInstance().getRepositoryType(RepositoryType.ORDERDETAILS);

    @Override
    public Boolean addOrderDetails(OrderDetails orderDetails) throws SQLException {
        OrderDetailsEntity entity = new ModelMapper().map(orderDetails, OrderDetailsEntity.class);
        return orderDetailsRepository.add(entity);
    }

    @Override
    public Boolean updateOrderDetails(OrderDetails orderDetails) throws SQLException {
        OrderDetailsEntity entity = new ModelMapper().map(orderDetails, OrderDetailsEntity.class);
        return orderDetailsRepository.update(entity);
    }

    @Override
    public Account searchOrderDetailsById(String id) throws SQLException {
        return null;
    }

    @Override
    public Boolean deleteOrderDetailsById(String id) throws SQLException {
        return null;
    }

    @Override
    public List<Account> getAllOrderDetails() throws SQLException {
        return List.of();
    }
}
