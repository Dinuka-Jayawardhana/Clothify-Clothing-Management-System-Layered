package repository.custom;

import entity.AccountEntity;
import entity.OrderDetailsEntity;
import repository.CrudRepository;
import repository.SuperRepository;

public interface OrderDetailsRepository extends SuperRepository, CrudRepository<OrderDetailsEntity,String> {
}
