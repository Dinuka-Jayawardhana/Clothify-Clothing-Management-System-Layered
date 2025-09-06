package service;

import dto.OrderDetails;
import service.custom.Impl.*;
import util.ServiceType;

import static util.RepositoryType.PRODUCT;

public class ServiceFactory {
    private static ServiceFactory instance;

    private ServiceFactory() {
    }

    public static ServiceFactory getInstance() {
        return instance==null? instance=new ServiceFactory():instance;
    }

    public <T extends SuperService> T getServiceType(ServiceType type){
        switch (type){
            case PRODUCT: return(T) new ProductServiceImpl();
            case USER: return(T) new UserServiceImpl();
            case ACCOUNT: return(T) new AccountServiceImpl();
            case SUPPLIER: return(T) new SupplierServiceImpl();
            case ORDER: return(T) new OrderServiceImpl();
            case ORDERDETAILS: return(T) new OrderDetailsServiceImpl();
        }
        return null;
    }
}
