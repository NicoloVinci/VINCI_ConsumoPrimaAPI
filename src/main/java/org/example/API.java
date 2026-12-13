package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class API {

    private final ObjectMapper mapper;
    private final HttpClient client;

    public API() {
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
        this.mapper = new ObjectMapper();
    }

    public Pokemon getPokemon(String identifier) throws URISyntaxException, IOException, InterruptedException {
        final String BASE_URL = "https://pokeapi.co/api/v2/";
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(new URI(BASE_URL + "pokemon/" + identifier))
                .timeout(Duration.ofSeconds(10))
                .build(); //ritorna un oggetto istanziato con le cose che ho richiesto
        HttpResponse<String> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (httpResponse.statusCode() != 200) {
            throw new RuntimeException("Error: " + httpResponse.statusCode());
        }
        JsonNode rootNode = mapper.readTree(httpResponse.body());
        if (rootNode.path("types").size() < 2) {
            return new Pokemon(rootNode.path("id").asInt(), rootNode.path("name").asText(), rootNode.path("types").get(0).path("type").path("name").asText(), null);
        }
        return new Pokemon(rootNode.path("id").asInt(), rootNode.path("name").asText(), rootNode.path("types").get(0).path("type").path("name").asText(), rootNode.path("types").get(1).path("type").path("name").asText());
    }
}