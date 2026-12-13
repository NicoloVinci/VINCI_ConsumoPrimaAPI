package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {

    private ObjectMapper mapper;
    private final String BASE_URL = "https://pokeapi.co/api/v2/";
    private HttpClient client;

    public API() {
        this.client = HttpClient.newHttpClient();
        this.mapper = new ObjectMapper();
    }

    public Pokemon getPokemonByName(String name) throws URISyntaxException, IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(new URI(BASE_URL + "pokemon/" + name))
                .build(); //ritorna un oggetto istanziato con le cose che ho richiesto
        HttpResponse<String> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
        if(httpResponse.statusCode() != 200) {
            throw new RuntimeException("Error: " + httpResponse.statusCode() + "\n");
        }
        JsonNode rootNode = mapper.readTree(httpResponse.body());
        return new Pokemon(rootNode.path("id").asInt(), rootNode.path("name").asText(), rootNode.path("types").get(0).path("type").path("name").asText(), rootNode.path("types").get(1).path("type").path("name").asText());
    }

    public Pokemon getPokemonById(int id) throws URISyntaxException, IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(new URI(BASE_URL + "pokemon/" + id))
                .build(); //ritorna un oggetto istanziato con le cose che ho richiesto
        HttpResponse<String> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
        if(httpResponse.statusCode() != 200) {
            throw new RuntimeException("Error: " + httpResponse.statusCode() + "\n");
        }
        JsonNode rootNode = mapper.readTree(httpResponse.body());
        return new Pokemon(rootNode.path("id").asInt(), rootNode.path("name").asText(), rootNode.path("types").get(0).path("type").path("name").asText(), rootNode.path("types").get(1).path("type").path("name").asText());
    }
}