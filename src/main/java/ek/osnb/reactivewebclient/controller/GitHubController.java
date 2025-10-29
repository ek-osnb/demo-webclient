package ek.osnb.reactivewebclient.controller;

import ek.osnb.reactivewebclient.client.GitHubClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/github")
public class GitHubController {
    private final GitHubClient client;

    public GitHubController(GitHubClient client) {
        this.client = client;
    }

    @GetMapping("/{orgs}")
    public Mono<ResponseEntity<GitHubClient.Orgs>> getOrgs(@PathVariable String orgs) {
        return client.getOrgs(orgs).map(ResponseEntity::ok).defaultIfEmpty(ResponseEntity.notFound().build());
    }

}
