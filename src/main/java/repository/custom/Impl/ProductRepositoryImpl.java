package repository.custom.Impl;

import dto.Product;
import entity.ProductCategoryEntity;
import entity.ProductEntity;
import javafx.scene.control.Alert;
import repository.custom.ProductRepository;
import util.crudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductRepositoryImpl implements ProductRepository {
    @Override
    public boolean add(ProductEntity entity) throws SQLException {
        return crudUtil.execute(
                "INSERT INTO products (product_id, name, category, unit_price, total_units,image_path,supplier_id) VALUES (?, ?, ?, ?, ?,?,?)",
                entity.getProductID(),
                entity.getProductName(),
                entity.getProductCategory(),
                entity.getProductUnitPrice(),
                entity.getProductTotalUnits(),
                entity.getProductImgPath(),
                entity.getSupplierID()
        );
    }

    @Override
    public boolean update(ProductEntity entity) throws SQLException {
        return crudUtil.execute(
                "UPDATE products SET name = ?, category = ?, unit_price = ?, total_units = ?,image_path = ?,  supplier_id = ? WHERE product_id = ?",
                entity.getProductName(),
                entity.getProductCategory(),
                entity.getProductUnitPrice(),
                entity.getProductTotalUnits(),
                entity.getProductImgPath(),
                entity.getSupplierID(),
                entity.getProductID()
        );
    }

    @Override
    public boolean deleteByID(String id) throws SQLException {
        return crudUtil.execute("DELETE FROM products WHERE product_id = ?", id);
    }

    @Override
    public ProductEntity searchById(String id) throws SQLException {
        ResultSet resultSet = crudUtil.execute("SELECT * FROM products WHERE product_id = ? ",id);

        if (resultSet.next()) {
            return new ProductEntity(
                    resultSet.getString("product_id"),
                    resultSet.getString("name"),
                    resultSet.getString("category"),
                    resultSet.getDouble("unit_price"),
                    resultSet.getInt("total_units"),
                    resultSet.getString("image_path"),
                    resultSet.getString("supplier_id")
            );
        }
        return null;
    }

    @Override
    public List<ProductEntity> getAll() throws SQLException {
        ResultSet resultSet = crudUtil.execute("select * from products");
        List<ProductEntity> itemList = new ArrayList<>();

        while (resultSet.next()) {
            itemList.add(new ProductEntity(
                    resultSet.getString("product_id"),
                    resultSet.getString("name"),
                    resultSet.getString("category"),
                    resultSet.getDouble("unit_price"),
                    resultSet.getInt("total_units"),
                    resultSet.getString("image_path"),
                    resultSet.getString("supplier_id"))
            );

        }
        return itemList;
    }

    @Override
    public Boolean isProductExcist(String productID) throws SQLException {
        ResultSet resultSet = crudUtil.execute("SELECT product_id FROM products WHERE product_id = ?", productID);
        return resultSet.next();
    }

    @Override
    public List<ProductCategoryEntity> getProductCategoryTotals() throws SQLException {
        String query = "SELECT category, total_units FROM products";
        ResultSet rs = crudUtil.execute(query);

        List<ProductCategoryEntity> list = new ArrayList<>();
        while (rs.next()) {
            String category = rs.getString("category");
            int totalUnits = rs.getInt("total_units");
            list.add(new ProductCategoryEntity(category, totalUnits));
        }
        return list;
    }

}
