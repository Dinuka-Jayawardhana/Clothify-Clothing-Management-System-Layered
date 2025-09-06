package service.custom;

import dto.Supplier;
import dto.User;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface SupplierService extends SuperService {
    Boolean addSupplier(Supplier supplier) throws SQLException;
    Boolean updateSupplier(Supplier supplier) throws SQLException;
    Supplier searchSupplierById(String id) throws SQLException;
    Boolean deleteSupplierById(String id) throws SQLException;
    List<Supplier> getAllSupplier() throws SQLException;
    String nextSupplierID() throws SQLException;
    boolean isSupplierExists(String name, String company, String email, String phoneNo) throws SQLException;
}
