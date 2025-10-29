package ek.osnb.reactivewebclient.controller;

import ek.osnb.reactivewebclient.client.JsonplaceholderClient;
import ek.osnb.reactivewebclient.service.JsonplaceholderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/users")
public class JsonplaceholderController {

    private final JsonplaceholderService service;

    public JsonplaceholderController(JsonplaceholderService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<?> getUsers(@RequestParam(required = false, defaultValue = "false") boolean posts) {
        System.out.println("JsonplaceholderController: getUsers called with posts=" + posts);
        if (posts) {
            return service.getUsersWithPosts();
        }
        return service.getUsers();
    }

    @PostMapping
    public Mono<ResponseEntity<JsonplaceholderClient.User>> createUser(@RequestBody JsonplaceholderClient.User user) {
        System.out.println("JsonplaceholderController: createUser called with user=" + user);
        return service.createUser(user)
                .map(newUser -> ResponseEntity.status(HttpStatus.CREATED).body(newUser))
                .defaultIfEmpty(ResponseEntity.badRequest().build());
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteUser(@PathVariable Long id) {
        System.out.println("JsonplaceholderController: deleteUser called with id=" + id);
        return service.deleteUser(id).then(Mono.just(ResponseEntity.noContent().build()));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<JsonplaceholderClient.User>> updateUser(@PathVariable Long id, @RequestBody JsonplaceholderClient.User user) {
        System.out.println("JsonplaceholderController: updateUser called with id=" + id + ", user=" + user);
        return service.updateUser(id, user)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
