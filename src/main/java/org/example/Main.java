import org.example.API;
import org.example.Database;
import org.example.Pokemon;

import java.sql.SQLException;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main(String[] args) {
    Database db = null;
    Pokemon pokemon = null;
    String risposta = null;
    try {
        db = Database.getInstance();
    } catch (SQLException e) {
        System.err.println("Errore nella connessione al database: " + e.getMessage());
    }
    API api = new API();
    do {
        risposta = readln("Vuoi cercare un pokemon tramite id o tramite nome? (id/nome) ");
        if(risposta.equalsIgnoreCase("id")) {
            try {
                int id = Integer.parseInt(readln("Inserisci l'id del pokemon: "));
                pokemon = db.selectPokemon(id);
                if(pokemon != null) {
                    println("Pokemon trovato!" + "\n" + pokemon);
                } else {
                    println("Pokemon non trovato, sto cercando tramite API...");
                    pokemon = api.getPokemonById(id);
                    db.insertPokemon(pokemon.getId(), pokemon.getName(), pokemon.getType1(), pokemon.getType2());
                    println("Pokemon trovato tramite API!" + "\n" + pokemon);
                }
            } catch (Exception e) {
                System.err.println("Pokemon non trovato: " + e.getMessage());
            }

        } else if (risposta.equalsIgnoreCase("nome")) {
            try {
                String name = readln("Inserisci il nome del pokemon: ");
                pokemon = db.selectPokemon(name);
                if(pokemon != null) {
                    println("Pokemon trovato!" + "\n" + pokemon);
                } else {
                    println("Pokemon non trovato, sto cercando tramite API...");
                    pokemon = api.getPokemonByName(name);
                    db.insertPokemon(pokemon.getId(), pokemon.getName(), pokemon.getType1(), pokemon.getType2());
                    println("Pokemon trovato tramite API!" + "\n" + pokemon);
                }
            } catch (Exception e) {
                System.err.println("Pokemon non trovato: " + e.getMessage());
            }
        } else {
            System.err.println("Input non valido.");
        }
    } while (readln("Eseguire una nuova ricerca? (si/no) ").equalsIgnoreCase("si"));
}