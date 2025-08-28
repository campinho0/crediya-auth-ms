package co.com.crediya.api.handler;

import co.com.crediya.model.user.model.ApiResponse;
import co.com.crediya.model.user.model.User;
import co.com.crediya.usecase.auth.AuthUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Log
public class Handler {
    private  final AuthUseCase authUseCase;

    private final String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

    public Mono<ServerResponse> getALlUsers(ServerRequest serverRequest) {
        log.info("Handler: Getting all users");
        return ServerResponse.ok().body(authUseCase.getAllUsers(), Object.class);
    }

    public Mono<ServerResponse> saveUser(ServerRequest serverRequest) {
        log.info("Handler: Saving user");
        return serverRequest.bodyToMono(User.class)
                .flatMap(this::validateUser)
                .flatMap(authUseCase::saveUser)
                .map(ApiResponse::success)
                .flatMap(response -> ServerResponse.ok().bodyValue(response))
                .onErrorResume(e -> {
                    return ServerResponse.badRequest()
                            .bodyValue(ApiResponse.error(e.getMessage()));
                });
    }

    private Mono<User> validateUser(User user) {
        return Mono.just(user)
                .filter(u -> u.getName() != null && !u.getName().trim().isEmpty())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Name cannot be null or empty")))
                .filter(u -> u.getLastName() != null && !u.getLastName().trim().isEmpty())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Last name cannot be null or empty")))
                .filter(u -> u.getEmail() != null && !u.getEmail().trim().isEmpty())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Email cannot be null or empty")))
                .filter(u -> u.getSalary() != null)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Base salary cannot be null")))
                .filter(u -> u.getEmail().matches(emailRegex))
                .switchIfEmpty(Mono.error(new IllegalArgumentException("The email format is invalid.")))
                .filter(u -> u.getSalary() != null)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Base salary cannot be null")))
                .filter(u -> u.getSalary() >= 0 && u.getSalary() <= 15000000)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("The salary must be between 0 and 15,000,000.")));
    }



}
