import org.example.API;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main(String[] args) {
    API api = new API();
    do {
        if(readln("Vuoi cercare un pokemon tramite id o tramite nome? (id/nome)").equalsIgnoreCase("id")) {
            try {
                api.getPokemonById(readln("Inserisci l'id del pokemon: "));
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }

        } else if (readln("Vuoi cercare un pokemon tramite id o tramite nome? (id/nome)").equalsIgnoreCase("nome")) {
            try {
                api.getPokemonByName(readln("Inserisci il nome del pokemon: "));
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        } else {
            System.err.println("Input non valido.");
        }
    } while (readln("Eseguire una nuova ricerca? (si/no)").equalsIgnoreCase("si"));
}