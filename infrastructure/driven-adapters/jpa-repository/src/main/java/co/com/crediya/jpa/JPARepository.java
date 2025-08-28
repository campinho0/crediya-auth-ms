package co.com.crediya.jpa;

import co.com.crediya.jpa.entity.UserData;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

public interface JPARepository extends CrudRepository<UserData, Long>, QueryByExampleExecutor<UserData> {
    UserData findByEmail(String email);
}
