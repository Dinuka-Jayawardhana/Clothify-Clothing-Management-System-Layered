package service.custom.Impl;

import dto.Product;
import dto.Supplier;
import dto.User;
import entity.ProductEntity;
import entity.SupplierEntity;
import org.modelmapper.ModelMapper;
import repository.DaoFactory;
import repository.custom.ProductRepository;
import repository.custom.SupplierRepository;
import service.custom.SupplierService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class SupplierServiceImpl implements SupplierService {

    SupplierRepository supplierRepository= DaoFactory.getInstance().getRepositoryType(RepositoryType.SUPPLIER);

    @Override
    public Boolean addSupplier(Supplier supplier) throws SQLException {
        SupplierEntity entity = new ModelMapper().map(supplier, SupplierEntity.class);
        return supplierRepository.add(entity);
    }

    @Override
    public Boolean updateSupplier(Supplier supplier) throws SQLException {
        SupplierEntity entity = new ModelMapper().map(supplier, SupplierEntity.class);
        return supplierRepository.update(entity);
    }

    @Override
    public Supplier searchSupplierById(String id) throws SQLException {
        SupplierEntity entity = supplierRepository.searchById(id);
        if (entity == null) return null;
        return new ModelMapper().map(entity, Supplier.class);
    }

    @Override
    public Boolean deleteSupplierById(String id) throws SQLException {
        return supplierRepository.deleteByID(id);
    }

    @Override
    public List<Supplier> getAllSupplier() throws SQLException {
        List<SupplierEntity> entityList = supplierRepository.getAll();
        ModelMapper modelMapper = new ModelMapper();

        return entityList.stream()
                .map(entity -> modelMapper.map(entity, Supplier.class))
                .collect(Collectors.toList());
    }

    @Override
    public String nextSupplierID() throws SQLException {
        return supplierRepository.nextSupplierID();
    }

    @Override
    public boolean isSupplierExists(String name, String company, String email, String phoneNo) throws SQLException {
        return supplierRepository.isSupplierExists(name, company, email, phoneNo);
    }

}
