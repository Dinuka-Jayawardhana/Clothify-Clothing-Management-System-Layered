package service.custom.Impl;

import dto.Account;
import dto.Product;
import entity.AccountEntity;
import entity.ProductEntity;
import org.modelmapper.ModelMapper;
import repository.DaoFactory;
import repository.custom.AccountRepository;
import repository.custom.ProductRepository;
import service.custom.AccountService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class AccountServiceImpl implements AccountService {

    AccountRepository accountRepository= DaoFactory.getInstance().getRepositoryType(RepositoryType.ACCOUNT);

    @Override
    public Boolean addAccount(Account account) throws SQLException {
        AccountEntity entity = new ModelMapper().map(account, AccountEntity.class);
        return accountRepository.add(entity);
    }

    @Override
    public Boolean updateAccount(Account account) throws SQLException {
        AccountEntity entity = new ModelMapper().map(account, AccountEntity.class);
        return accountRepository.update(entity);
    }

    @Override
    public Account searchAccountById(String id) throws SQLException {
        AccountEntity entity = accountRepository.searchById(id);
        if (entity == null) return null;
        return new ModelMapper().map(entity, Account.class);
    }

    @Override
    public Boolean deleteAccountById(String id) throws SQLException {
        return accountRepository.deleteByID(id);
    }

    @Override
    public List<Account> getAllAccount() throws SQLException {
        List<AccountEntity> entityList = accountRepository.getAll();
        ModelMapper modelMapper = new ModelMapper();

        return entityList.stream()
                .map(entity -> modelMapper.map(entity, Account.class))
                .collect(Collectors.toList());
    }

    @Override
    public Boolean isAccountExcist(String userID) throws SQLException {
        return accountRepository.isAccountExcist(userID);
    }
}
