package com.webclient.demo.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class PokeAPIClient {

    private final WebClient webClient;

    public PokeAPIClient(
        WebClient.Builder builder, 
        @Value("${app.pokeapiclient.base-url}") String baseUrl) {
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    /**
     * Prints the details of a Pokémon by its name.
     * @param name
     */
    public String getPokemonByName(String name) {
        String response = webClient.get()
                .uri("/pokemon/{name}", name)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(String.class)
                .block();
        
        return response;
    }
}
