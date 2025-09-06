package service.custom.Impl;

import dto.Product;
import dto.ProductCategory;
import entity.ProductCategoryEntity;
import entity.ProductEntity;
import org.modelmapper.ModelMapper;
import repository.DaoFactory;
import repository.custom.Impl.ProductRepositoryImpl;
import repository.custom.ProductRepository;
import service.custom.ProductService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProductServiceImpl implements ProductService {

    ProductRepository productRepository= DaoFactory.getInstance().getRepositoryType(RepositoryType.PRODUCT);

    @Override
    public Boolean addProduct(Product product) throws SQLException {
        ProductEntity entity = new ModelMapper().map(product, ProductEntity.class);
        return productRepository.add(entity);
    }

    @Override
    public Boolean updateProduct(Product product) throws SQLException {
        ProductEntity entity = new ModelMapper().map(product, ProductEntity.class);
        return productRepository.update(entity);
    }

    @Override
    public Product searchProductById(String id) throws SQLException {
        ProductEntity entity = productRepository.searchById(id);
        if (entity == null) return null;
        return new ModelMapper().map(entity, Product.class);
    }

    @Override
    public Boolean deleteProductById(String id) throws SQLException {
        return productRepository.deleteByID(id);
    }

    @Override
    public List<Product> getAllProduct() throws SQLException {
        List<ProductEntity> entityList = productRepository.getAll();
        ModelMapper modelMapper = new ModelMapper();

        return entityList.stream()
                .map(entity -> modelMapper.map(entity, Product.class))
                .collect(Collectors.toList());
    }

    @Override
    public Boolean isProductExcist(String productID) throws SQLException {
        return productRepository.isProductExcist(productID);
    }

    @Override
    public List<ProductCategory> getProductCategoryTotals() throws SQLException {
        List<ProductCategoryEntity> entities = productRepository.getProductCategoryTotals();
        List<ProductCategory> dtoList = new ArrayList<>();

        for (ProductCategoryEntity e : entities) {
            String category = e.getCategory();

            // Normalize categories
            if (category.equalsIgnoreCase("Women")) category = "Ladies";
            else if (category.equalsIgnoreCase("Men")) category = "Gents";
            else if (category.equalsIgnoreCase("Kids")) category = "Kids";

            dtoList.add(new ProductCategory(category, e.getTotalUnits()));
        }
        return dtoList;
    }


}
