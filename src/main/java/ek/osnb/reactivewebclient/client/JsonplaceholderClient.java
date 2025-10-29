package ek.osnb.reactivewebclient.client;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class JsonplaceholderClient {
    private final WebClient client;

//    public JsonplaceholderClient(WebClient.Builder builder) {
//        this.client = builder
//                .baseUrl("https://jsonplaceholder.typicode.com")
//                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
//                .build();
//    }

    public JsonplaceholderClient(@Qualifier("jsonPlaceholderClient") WebClient client) {
        this.client = client;
    }

    public record Post(Long userId, Long id, String title, String body) {}

    public Flux<Post> getPosts() {
        return client.get()
                .uri("/posts")
                .retrieve()
                .bodyToFlux(Post.class);
    }

    public record User(Long id, String name) {}

    public Flux<User> getUsers() {
        return client.get()
                .uri("/users")
                .retrieve()
                .bodyToFlux(User.class);
    }

    public Mono<User> createUser(User user) {
        return client.post()
                .uri("/users")
                .bodyValue(user)
                .retrieve()
                .bodyToMono(User.class);
    }

    public Mono<Void> deleteUser(Long userId) {
        return client.delete()
                .uri("/users/{id}", userId)
                .retrieve()
                .bodyToMono(Void.class);
    }

    public Mono<User> updateUser(Long userId, User user) {
        return client.put()
                .uri("/users/{id}", userId)
                .bodyValue(user)
                .retrieve()
                .bodyToMono(User.class);
    }
}
