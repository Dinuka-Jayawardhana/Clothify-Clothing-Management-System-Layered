package repository.custom;

import entity.ProductCategoryEntity;
import entity.ProductEntity;
import repository.CrudRepository;
import repository.SuperRepository;

import java.sql.SQLException;
import java.util.List;

public interface ProductRepository extends SuperRepository,CrudRepository<ProductEntity,String> {
    Boolean isProductExcist(String productID) throws SQLException;
    List<ProductCategoryEntity> getProductCategoryTotals() throws SQLException;
}
