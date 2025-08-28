package co.com.crediya.usecase.auth;

import co.com.crediya.model.user.model.User;
import co.com.crediya.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Log
public class AuthUseCase {
    private final UserRepository userRepository;

    public Flux<User> getAllUsers() {
        log.info("UseCase: Getting all users");
        return userRepository.getAllUsers();
    }

    public Mono<User> saveUser(User user) {
        log.info("UseCase: Saving user");
        return userRepository.saveUser(user);
    }
}
