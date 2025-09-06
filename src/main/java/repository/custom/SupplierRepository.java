package repository.custom;

import entity.ProductEntity;
import entity.SupplierEntity;
import repository.CrudRepository;
import repository.SuperRepository;

import java.sql.SQLException;

public interface SupplierRepository extends SuperRepository, CrudRepository<SupplierEntity,String> {
    String nextSupplierID() throws SQLException;
    boolean isSupplierExists(String name, String company, String email, String phoneNo) throws SQLException;
}
