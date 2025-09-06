package repository.custom.Impl;

import dto.Supplier;
import entity.SupplierEntity;
import javafx.scene.control.Alert;
import repository.custom.SupplierRepository;
import util.crudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierRepositoryImpl implements SupplierRepository {
    @Override
    public boolean add(SupplierEntity entity) throws SQLException {
        return crudUtil.execute(
                "INSERT INTO suppliers (supplier_id, name, company, email, phone_no, items) VALUES (?, ?, ?, ?, ?, ?)",
                entity.getSupplierID(),
                entity.getSupplierName(),
                entity.getSupplierCompany(),
                entity.getSupplierEmail(),
                entity.getSupplierPhoneNo(),
                entity.getSupplierItemDiscription()
        );
    }

    @Override
    public boolean update(SupplierEntity entity) throws SQLException {
        return crudUtil.execute(
                "UPDATE Suppliers SET name = ?, company = ?, email = ?, phone_no = ?, items = ? WHERE supplier_id = ? ",
                entity.getSupplierName(),
                entity.getSupplierCompany(),
                entity.getSupplierEmail(),
                entity.getSupplierPhoneNo(),
                entity.getSupplierItemDiscription(),
                entity.getSupplierID()
        );
    }

    @Override
    public boolean deleteByID(String id) throws SQLException {
        return crudUtil.execute(
                "DELETE FROM suppliers WHERE supplier_id = ? OR name = ? OR company = ?",
                id, id, id
        );
    }

    @Override
    public SupplierEntity searchById(String id) throws SQLException {
        ResultSet resultSet = crudUtil.execute(
                "SELECT * FROM suppliers WHERE supplier_id = ? OR name = ? OR company = ?",
                id, id, id
        );


        if (resultSet.next()) {
            new Alert(Alert.AlertType.INFORMATION, "Supplier found successfully.").show();
            System.out.println("upplier found successfully.");
            return new SupplierEntity(
                    resultSet.getString("supplier_id"),
                    resultSet.getString("name"),
                    resultSet.getString("company"),
                    resultSet.getString("email"),
                    resultSet.getString("phone_no"),
                    resultSet.getString("items")
            );
        }
        return null;
    }

    @Override
    public List<SupplierEntity> getAll() throws SQLException {
        List<SupplierEntity> supplierList = new ArrayList<>();
        ResultSet resultSet = crudUtil.execute("SELECT * FROM suppliers");

        while (resultSet.next()) {
            supplierList.add(new SupplierEntity(
                    resultSet.getString("supplier_id"),
                    resultSet.getString("name"),
                    resultSet.getString("company"),
                    resultSet.getString("email"),
                    resultSet.getString("phone_no"),
                    resultSet.getString("items")
            ));
        }
        return supplierList;
    }

    @Override
    public String nextSupplierID() throws SQLException {
        ResultSet rs = crudUtil.execute("SELECT supplier_id FROM suppliers ORDER BY supplier_id DESC LIMIT 1");
        if (rs.next()) {
            String lastID = rs.getString("supplier_id"); // e.g. "U023"
            int numericPart = Integer.parseInt(lastID.substring(1)); // extract "023" → 23
            int nextIDNum = numericPart + 1;
            return String.format("S%03d", nextIDNum);
        } else {
            // No records in DB, start from U001
            return "S001";
        }
    }

    @Override
    public boolean isSupplierExists(String name, String company, String email, String phoneNo) throws SQLException {
        ResultSet rs = crudUtil.execute(
                "SELECT supplier_id FROM suppliers WHERE name = ? AND company = ? AND email = ? AND phone_no = ?",
                name, company, email, phoneNo
        );
        return rs.next(); // true if supplier exists
    }
}
