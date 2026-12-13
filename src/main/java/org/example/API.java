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

    public String getPokemonByName(String name) throws URISyntaxException, IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(new URI(BASE_URL + "pokemon/" + name))
                .build(); //ritorna un oggetto istanziato con le cose che ho richiesto
        HttpResponse<String> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
        if(httpResponse.statusCode() != 200) {
            throw new RuntimeException("Error: " + httpResponse.statusCode() + "\n");
        }
        JsonNode rootNode = mapper.readTree(httpResponse.body());
        if(rootNode.path("types").size() == 1) {
            return "Il pokemon " + rootNode.path("name").asText() + " (id " + rootNode.path("id").asText() + ") è di tipo " + rootNode.path("types").get(0).path("type").path("name").asText();
        }
        return "Il pokemon " + rootNode.path("name").asText() + " (id " + rootNode.path("id").asText() + ") è di tipo " + rootNode.path("types").get(0).path("type").path("name").asText() + " e di tipo " + rootNode.path("types").get(1).path("type").path("name").asText();
    }

    public String getPokemonById(int id) throws URISyntaxException, IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(new URI(BASE_URL + "pokemon/" + id))
                .build(); //ritorna un oggetto istanziato con le cose che ho richiesto
        HttpResponse<String> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
        if(httpResponse.statusCode() != 200) {
            throw new RuntimeException("Error: " + httpResponse.statusCode() + "\n");
        }
        JsonNode rootNode = mapper.readTree(httpResponse.body());
        if(rootNode.path("types").size() == 1) {
            return "Il pokemon " + rootNode.path("name").asText() + " (id " + rootNode.path("id").asText() + ") è di tipo " + rootNode.path("types").get(0).path("type").path("name").asText();
        }
        return "Il pokemon " + rootNode.path("name").asText() + " (id " + rootNode.path("id").asText() + ") è di tipo " + rootNode.path("types").get(0).path("type").path("name").asText() + " e di tipo " + rootNode.path("types").get(1).path("type").path("name").asText();
    }
}