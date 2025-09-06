package repository.custom.Impl;

import dto.User;
import entity.GenderCountEntity;
import entity.UserEntity;
import javafx.scene.control.Alert;
import repository.custom.UserRepository;
import util.crudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository {
    @Override
    public boolean add(UserEntity entity) throws SQLException {
        return crudUtil.execute(
                "INSERT INTO user (user_id, name, email, phone_no, address,nic, gender, dob, post) VALUES (?, ?, ?, ?, ?, ?, ?, ?,?)",
                entity.getUserID(),
                entity.getUserName(),
                entity.getUserEmail(),
                entity.getUserPhoneNo(),
                entity.getUserAddress(),
                entity.getUserNIC(),
                entity.getUserGender(),
                entity.getUserDob(),
                entity.getUserPost()
        );
    }

    @Override
    public boolean update(UserEntity entity) throws SQLException {
        return crudUtil.execute(
                "UPDATE user SET name = ?, email = ?, phone_no = ?, address = ?, nic = ?, gender = ?, dob = ?, post = ? WHERE user_id = ? OR nic = ?",
                entity.getUserName(),
                entity.getUserEmail(),
                entity.getUserPhoneNo(),
                entity.getUserAddress(),
                entity.getUserNIC(),
                entity.getUserGender(),
                entity.getUserDob(),
                entity.getUserPost(),
                entity.getUserID(),
                entity.getUserNIC()

        );
    }

    @Override
    public boolean deleteByID(String id) throws SQLException {
        return crudUtil.execute(
                "DELETE FROM user WHERE user_id = ? OR nic = ?",
                id, id
        );
    }

    @Override
    public UserEntity searchById(String id) throws SQLException {
        ResultSet resultSet = crudUtil.execute("SELECT * FROM user WHERE user_id = ? OR nic = ?", id, id);

        if (resultSet.next()) {
            return new UserEntity(
                    resultSet.getString("user_id"),
                    resultSet.getString("name"),
                    resultSet.getString("email"),
                    resultSet.getString("phone_no"),
                    resultSet.getString("address"),
                    resultSet.getString("nic"),
                    resultSet.getString("gender"),
                    resultSet.getString("dob"),
                    resultSet.getString("post")
            );

        }
        return null;
    }

    @Override
    public List<UserEntity> getAll() throws SQLException {
        List<UserEntity> userList = new ArrayList<>();
        ResultSet resultSet = crudUtil.execute("SELECT * FROM user");

        while (resultSet.next()) {
            userList.add(new UserEntity(
                    resultSet.getString("user_id"),
                    resultSet.getString("name"),
                    resultSet.getString("email"),
                    resultSet.getString("phone_no"),
                    resultSet.getString("address"),
                    resultSet.getString("nic"),
                    resultSet.getString("gender"),
                    resultSet.getString("dob"),
                    resultSet.getString("post")
            ));
        }
        return userList;
    }

    @Override
    public String nextUserID() throws SQLException {
        ResultSet rs = crudUtil.execute("SELECT user_id FROM user ORDER BY user_id DESC LIMIT 1");
        if (rs.next()) {
            String lastID = rs.getString("user_id");
            int numericPart = Integer.parseInt(lastID.substring(1));
            int nextIDNum = numericPart + 1;
            return String.format("U%03d", nextIDNum);
        } else {
            // No records in DB, start from U001
            return "U001";
        }
    }

    @Override
    public Boolean isUserExcist(String userNIC) throws SQLException {
        ResultSet resultSet = crudUtil.execute("SELECT user_id FROM user WHERE nic = ?", userNIC);
        return resultSet.next();
    }

    @Override
    public List<GenderCountEntity> getUserCountByGender() throws SQLException {
        String query = "SELECT gender, COUNT(*) AS total_users FROM user GROUP BY gender";
        ResultSet rs = crudUtil.execute(query);

        List<GenderCountEntity> list = new ArrayList<>();
        while (rs.next()) {
            String gender = rs.getString("gender");
            int count = rs.getInt("total_users");
            list.add(new GenderCountEntity(gender, count));
        }
        return list;
    }

}
