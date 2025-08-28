package co.com.crediya.jpa;

import co.com.crediya.jpa.entity.UserData;
import co.com.crediya.jpa.helper.AdapterOperations;
import co.com.crediya.model.user.model.User;
import co.com.crediya.model.user.gateways.UserRepository;
import jakarta.transaction.Transactional;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class JPARepositoryAdapter extends AdapterOperations<User, UserData, Long, JPARepository> implements UserRepository {

    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, User.class));
    }

    @Override
    public Flux<User> getAllUsers() {
        return Flux.fromIterable(repository.findAll()).map(this::toEntity);
    }

    @Transactional
    @Override
    public Mono<User> saveUser(User user) {
        return validateIfExist(user)
                .then(Mono.fromCallable(() -> repository.save(toData(user))))
                .map(this::toEntity);
    }

    private Mono<UserData> validateIfExist(User user) {
        return Mono.fromCallable(() -> repository.findByEmail(user.getEmail()))
                .filter(userData -> userData != null)
                .flatMap(userData -> Mono.error(new RuntimeException("email already exist: " + user.getEmail())))
                .then(Mono.empty());
    }
}
