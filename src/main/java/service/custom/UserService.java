package service.custom;

import dto.GenderCount;
import dto.Product;
import dto.User;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface UserService extends SuperService {
    Boolean addUser(User user) throws SQLException;
    Boolean updateUser(User user) throws SQLException;
    User searchUserById(String id) throws SQLException;
    Boolean deleteUserById(String id) throws SQLException;
    List<User> getAllUser() throws SQLException;
    String nextUserID() throws SQLException;
    Boolean isUserExcist(String userNIC) throws SQLException;
    List<GenderCount> getUserCountByGender() throws SQLException;
}
