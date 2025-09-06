package service.custom;

import dto.Product;
import dto.ProductCategory;
import entity.ProductEntity;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface ProductService extends SuperService {
    Boolean addProduct(Product product) throws SQLException;
    Boolean updateProduct(Product product) throws SQLException;
    Product searchProductById(String id) throws SQLException;
    Boolean deleteProductById(String id) throws SQLException;
    List<Product> getAllProduct() throws SQLException;
    Boolean isProductExcist(String productID) throws SQLException;
    List<ProductCategory> getProductCategoryTotals() throws SQLException;
}
