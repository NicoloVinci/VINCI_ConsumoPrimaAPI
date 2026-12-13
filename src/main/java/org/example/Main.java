import org.example.API;
import org.example.Database;
import org.example.Pokemon;

import java.sql.SQLException;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main(String[] args) {
    Pokemon pokemon;
    String risposta = null;
    API api = new API();
    try (Database db = Database.getInstance()){
        do {
            risposta = readln("Vuoi cercare un pokemon tramite id o tramite nome? (id/nome) ").trim();
            if(risposta.equalsIgnoreCase("id")) {
                int id = 0;
                try {
                    id = Integer.parseInt(readln("Inserisci l'id del pokemon: ").trim());
                } catch (NumberFormatException e) {
                    System.err.println("Input non valido.");
                    continue;
                }
                try {
                    pokemon = db.selectPokemon(id);
                } catch (SQLException e) {
                    System.err.println("Errore nella ricerca del pokemon: " + e.getMessage());
                    continue;
                }
                if(pokemon != null) {
                    println("Pokemon trovato nel database!" + "\n" + pokemon);
                } else {
                    println("Pokemon non trovato nel database, sto cercando tramite API...");
                    try {
                        pokemon = api.getPokemon(String.valueOf(id));
                    } catch (URISyntaxException | IOException | InterruptedException | RuntimeException e) {
                        System.err.println("Errore nella chiamata API: " + e.getMessage());
                        continue;
                    }
                    try {
                        db.insertPokemon(pokemon);
                    } catch (SQLException e) {
                        System.err.println("Errore nell'inserimento del pokemon nel database: " + e.getMessage());
                        continue;
                    }
                    println("Pokemon trovato tramite API!" + "\n" + pokemon);
                }

            } else if (risposta.equalsIgnoreCase("nome")) {
                String name = readln("Inserisci il nome del pokemon: ").trim().toLowerCase();
                while(name.isBlank()) {
                    name = readln("Nome non valido. Inserisci il nome del pokemon: ").trim().toLowerCase();
                }
                try {
                    pokemon = db.selectPokemon(name);
                } catch (SQLException e) {
                    System.err.println("Errore nella ricerca del pokemon: " + e.getMessage());
                    continue;
                }
                if(pokemon != null) {
                    println("Pokemon trovato nel database!" + "\n" + pokemon);
                } else {
                    println("Pokemon non trovato nel database, sto cercando tramite API...");
                    try {
                        pokemon = api.getPokemon(name);
                    } catch (URISyntaxException | IOException | InterruptedException | RuntimeException e) {
                        System.err.println("Errore nella chiamata API: " + e.getMessage());
                        continue;
                    }
                    try {
                        db.insertPokemon(pokemon);
                    } catch (SQLException e) {
                        System.err.println("Errore nell'inserimento del pokemon nel database: " + e.getMessage());
                        continue;
                    }
                    println("Pokemon trovato tramite API!" + "\n" + pokemon);
                }
            } else {
                System.err.println("Input non valido.");
            }
        } while (readln("Eseguire una nuova ricerca? (si/no) ").trim().equalsIgnoreCase("si"));
    } catch (SQLException e) {
        System.err.println("Errore nella connessione al database: " + e.getMessage());
        System.err.println("Esco dal programma.");
        System.exit(1);
    }
}