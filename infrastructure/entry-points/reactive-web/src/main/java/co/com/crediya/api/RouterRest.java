package co.com.crediya.api;

import co.com.crediya.api.handler.Handler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    @Bean
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route()
                .GET("/api/users",
                        RequestPredicates.all(),
                        handler::getAllUsers)
                .withOpenApi(operation -> operation
                        .summary("Obtener todos los usuarios")
                        .description("Retorna todos los usuarios del sistema")
                        .operationId("getAllUsers"))
                .POST("/api/users",
                        RequestPredicates.all(),
                        handler::saveUser)
                .withOpenApi(operation -> operation
                        .summary("Crear usuario")
                        .description("Crea un nuevo usuario en el sistema")
                        .operationId("saveUser"))
                .build();
    }
}
