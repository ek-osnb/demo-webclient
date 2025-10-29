package ek.osnb.reactivewebclient.client;

import ek.osnb.reactivewebclient.exceptions.NotFoundException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class GitHubClient {
    private final WebClient client;

//    public GitHubClient(WebClient.Builder builder) {
//        this.client = builder
//                .baseUrl("https://api.github.com")
//                .build();
//    }

    public GitHubClient(@Qualifier("githubClient") WebClient client) {
        this.client = client;
    }

    public record Orgs(String login, Long followers) {}

    public Mono<Orgs> getOrgs(String org) {
        return client.get()
                .uri("/orgs/{org}", org)
                .retrieve()
                .onStatus(status -> status.isError(),
                        response -> response.bodyToMono(String.class)
                                .defaultIfEmpty("No response body")
                                .flatMap(body -> {
                                    if (response.statusCode().value() == 404) {
                                        return Mono.error(new NotFoundException(body));
                                    }
                                    return Mono.error(new RuntimeException(body));
                                }))
                .bodyToMono(Orgs.class);
    }
}