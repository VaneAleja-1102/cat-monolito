package com.example.zooanimalsapp.service;

import com.example.zooanimalsapp.model.CatFact;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class CatFactService {

    private final WebClient webClient;

    public CatFactService() {
        this.webClient = WebClient.builder()
                .baseUrl("https://catfact.ninja")
                .build();
    }

    public Mono<CatFact> getRandomCatFact() {
        return webClient
                .get()
                .uri("/fact")
                .retrieve()
                .bodyToMono(CatFact.class)
                .onErrorReturn(createDefaultFact());
    }

    public CatFact getRandomCatFactSync() {
        try {
            return getRandomCatFact().block();
        } catch (Exception e) {
            System.err.println("Error al obtener el Cat Fact: " + e.getMessage());
            return createDefaultFact();
        }
    }

    private CatFact createDefaultFact() {
        CatFact defaultFact = new CatFact();
        defaultFact.setFact("No hay dato disponible por ahora.");
        defaultFact.setLength(0);
        return defaultFact;
    }
}
