package ek.osnb.reactivewebclient.service;

import ek.osnb.reactivewebclient.client.JsonplaceholderClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class JsonplaceholderService {
    private final JsonplaceholderClient jsonplaceholderClient;

    public JsonplaceholderService(JsonplaceholderClient jsonplaceholderClient) {
        this.jsonplaceholderClient = jsonplaceholderClient;
    }

    public record UserWithPosts(Long id, String name, List<JsonplaceholderClient.Post> posts) {}

    public Flux<JsonplaceholderClient.User> getUsers() {
        return jsonplaceholderClient.getUsers();
    }

    public Flux<UserWithPosts> getUsersWithPosts() {
        Flux<JsonplaceholderClient.User> usersFlux = jsonplaceholderClient.getUsers();
        Flux<JsonplaceholderClient.Post> postsFlux = jsonplaceholderClient.getPosts();

        return usersFlux.flatMap(
                user -> postsFlux
                        .filter(post -> post.userId().equals(user.id()))
                        .collectList()
                        .map(posts -> new UserWithPosts(user.id(), user.name(), posts))
        );
    }

    public Mono<JsonplaceholderClient.User> createUser(JsonplaceholderClient.User user) {
        return jsonplaceholderClient.createUser(user);
    }

    public Mono<Void> deleteUser(Long userId) {
        return jsonplaceholderClient.deleteUser(userId);
    }

    public Mono<JsonplaceholderClient.User> updateUser(Long userId, JsonplaceholderClient.User user) {
        return jsonplaceholderClient.updateUser(userId, user);
    }
}
