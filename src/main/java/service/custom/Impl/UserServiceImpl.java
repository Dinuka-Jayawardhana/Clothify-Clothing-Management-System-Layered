package service.custom.Impl;

import dto.GenderCount;
import dto.Product;
import dto.User;
import entity.GenderCountEntity;
import entity.ProductEntity;
import entity.UserEntity;
import org.modelmapper.ModelMapper;
import repository.DaoFactory;
import repository.custom.ProductRepository;
import repository.custom.UserRepository;
import service.custom.UserService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UserServiceImpl implements UserService {

    UserRepository userRepository= DaoFactory.getInstance().getRepositoryType(RepositoryType.USER);

    @Override
    public Boolean addUser(User user) throws SQLException {
        UserEntity entity = new ModelMapper().map(user, UserEntity.class);
        return userRepository.add(entity);
    }

    @Override
    public Boolean updateUser(User user) throws SQLException {
        UserEntity entity = new ModelMapper().map(user, UserEntity.class);
        return userRepository.update(entity);
    }

    @Override
    public User searchUserById(String id) throws SQLException {
        UserEntity entity = userRepository.searchById(id);
        if (entity == null) return null;
        return new ModelMapper().map(entity, User.class);
    }

    @Override
    public Boolean deleteUserById(String id) throws SQLException {
        return userRepository.deleteByID(id);
    }

    @Override
    public List<User> getAllUser() throws SQLException {
        List<UserEntity> entityList = userRepository.getAll();
        ModelMapper modelMapper = new ModelMapper();

        return entityList.stream()
                .map(entity -> modelMapper.map(entity, User.class))
                .collect(Collectors.toList());
    }

    @Override
    public String nextUserID() throws SQLException {
        return userRepository.nextUserID();
    }

    @Override
    public Boolean isUserExcist(String userNIC) throws SQLException {
        return userRepository.isUserExcist(userNIC);
    }

    @Override
    public List<GenderCount> getUserCountByGender() throws SQLException {
        List<GenderCountEntity> entities = userRepository.getUserCountByGender();

        List<GenderCount> dtoList = new ArrayList<>();
        for (GenderCountEntity e : entities) {
            dtoList.add(new GenderCount(e.getGender(), e.getCount()));
        }
        return dtoList;
    }

}
