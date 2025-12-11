package com.webclient.demo.cli;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import com.webclient.demo.client.PokeAPIClient;

@ShellComponent
public class PokeCLI {

    private final PokeAPIClient pokeAPIClient;

    public PokeCLI(PokeAPIClient pokeAPIClient) {
        this.pokeAPIClient = pokeAPIClient;
    }

    @ShellMethod(key = "get-pokemon", value = "Get details of a Pokémon by its name")
    public String getPokemon(String name) {
        return pokeAPIClient.getPokemonByName(name);
    }
}
