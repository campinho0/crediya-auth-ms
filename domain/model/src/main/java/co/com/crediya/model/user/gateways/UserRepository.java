package co.com.crediya.model.user.gateways;

import co.com.crediya.model.user.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepository {
    Flux<User> getAllUsers();
    Mono<User> saveUser(User user);
}
