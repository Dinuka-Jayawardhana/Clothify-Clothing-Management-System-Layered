package repository;

import dto.OrderDetails;
import repository.custom.Impl.*;
import repository.custom.SupplierRepository;
import service.custom.Impl.SupplierServiceImpl;
import util.RepositoryType;

import static util.RepositoryType.PRODUCT;

public class DaoFactory {
    private static DaoFactory instance;
    private DaoFactory(){}

    public static DaoFactory getInstance() {
        return instance==null? instance=new DaoFactory():instance;
    }

    public <T extends SuperRepository>T getRepositoryType(RepositoryType type){
        switch (type){
            case PRODUCT:  return (T) new ProductRepositoryImpl();
            case USER:  return (T) new UserRepositoryImpl();
            case ACCOUNT:  return (T) new AccountRepositoryImpl();
            case SUPPLIER: return(T) new SupplierRepositoryImpl();
            case ORDER: return(T) new OrderRepositoryImpl();
            case ORDERDETAILS: return(T) new OrderDetailsRepositoryImpl();
        }
        return null;
    }
}
