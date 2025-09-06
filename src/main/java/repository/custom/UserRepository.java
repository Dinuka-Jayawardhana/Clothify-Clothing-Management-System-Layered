package repository.custom;

import dto.User;
import entity.GenderCountEntity;
import entity.ProductEntity;
import entity.UserEntity;
import repository.CrudRepository;
import repository.SuperRepository;

import java.sql.SQLException;
import java.util.List;

public interface UserRepository extends SuperRepository, CrudRepository<UserEntity,String> {
    String nextUserID() throws SQLException;
    Boolean isUserExcist(String userNIC) throws SQLException;
    List<GenderCountEntity> getUserCountByGender() throws SQLException;
}
