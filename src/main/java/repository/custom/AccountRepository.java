package repository.custom;

import entity.AccountEntity;
import repository.CrudRepository;
import repository.SuperRepository;

import java.sql.SQLException;

public interface AccountRepository extends SuperRepository, CrudRepository<AccountEntity,String> {
    Boolean isAccountExcist(String userID) throws SQLException;
}
