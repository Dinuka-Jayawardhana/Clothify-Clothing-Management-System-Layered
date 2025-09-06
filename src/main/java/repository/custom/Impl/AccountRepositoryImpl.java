package repository.custom.Impl;

import dto.Account;
import entity.AccountEntity;
import javafx.scene.control.Alert;
import repository.custom.AccountRepository;
import util.crudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccountRepositoryImpl implements AccountRepository {
    @Override
    public boolean add(AccountEntity entity) throws SQLException {
        return crudUtil.execute(
                "INSERT INTO accounts (user_id, name, email, password, role) VALUES (?, ?, ?, ?, ?)",
                entity.getUserID(),
                entity.getUserName(),
                entity.getUserEmail(),
                entity.getUserPassword(),
                entity.getUserRole()
        );
    }

    @Override
    public boolean update(AccountEntity entity) throws SQLException {
        return crudUtil.execute(
                "UPDATE accounts SET name = ?, email = ?, password = ?, role = ? WHERE user_id = ? ",
                entity.getUserName(),
                entity.getUserEmail(),
                entity.getUserPassword(),
                entity.getUserRole(),
                entity.getUserID()
        );
    }

    @Override
    public boolean deleteByID(String id) throws SQLException {
        return crudUtil.execute("DELETE FROM accounts WHERE user_id = ?", id);
    }

    @Override
    public AccountEntity searchById(String id) throws SQLException {
        ResultSet resultSet = crudUtil.execute(
                "SELECT * FROM accounts WHERE user_id = ? OR name = ? OR email = ?",
                id, id, id
        );

        if (resultSet.next()) {
            return new AccountEntity(
                    resultSet.getString("user_id"),
                    resultSet.getString("name"),
                    resultSet.getString("email"),
                    resultSet.getString("password"),
                    resultSet.getString("role")
            );
        }
        return null;
    }

    @Override
    public List<AccountEntity> getAll() throws SQLException {
        List<AccountEntity> accountDataList = new ArrayList<>();
        ResultSet resultSet = crudUtil.execute("SELECT * FROM accounts");

        while (resultSet.next()) {
            accountDataList.add(new AccountEntity(
                    resultSet.getString("user_id"),
                    resultSet.getString("name"),
                    resultSet.getString("email"),
                    resultSet.getString("password"),
                    resultSet.getString("role")
            ));
        }
        return accountDataList;
    }

    @Override
    public Boolean isAccountExcist(String userID) throws SQLException {
        ResultSet resultSet = crudUtil.execute("SELECT user_id FROM accounts WHERE user_id = ?", userID);
        return resultSet.next();
    }

}
