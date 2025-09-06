package service.custom;

import dto.Account;
import dto.Product;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface AccountService extends SuperService {
    Boolean addAccount(Account account) throws SQLException;
    Boolean updateAccount(Account account) throws SQLException;
    Account searchAccountById(String id) throws SQLException;
    Boolean deleteAccountById(String id) throws SQLException;
    List<Account> getAllAccount() throws SQLException;
    Boolean isAccountExcist(String userID) throws SQLException;
}
