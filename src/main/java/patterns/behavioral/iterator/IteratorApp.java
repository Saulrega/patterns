package patterns.behavioral.iterator;

import patterns.behavioral.iterator.cards.Card;
import patterns.behavioral.iterator.cards.CardCollection;
import patterns.behavioral.iterator.cards.CardIterator;
import patterns.behavioral.iterator.example.Pokemon;
import patterns.behavioral.iterator.example.PokemonCollection;
import patterns.behavioral.iterator.example.PokemonIterator;

/**
 * ! Patrón Iterator
 * Este patrón permite recorrer los elementos de una colección sin exponer la estructura interna
 * de la colección.
 *
 * * Es útil cuando se necesita recorrer una colección de elementos sin importar cómo se almacenan
 * los elementos.
 *
 * https://refactoring.guru/es/design-patterns/iterator
 */
public class IteratorApp {

    public static void main(String[] args) {
//        PokemonCollection pokedex = new PokemonCollection();
//
//        pokedex.addPokemon(new Pokemon("Pikachu", "Eléctrico"));
//        pokedex.addPokemon(new Pokemon("Charmander", "Fuego"));
//        pokedex.addPokemon(new Pokemon("Squirtle", "Agua"));
//        pokedex.addPokemon(new Pokemon("Bulbasaur", "Planta"));
//        pokedex.addPokemon(new Pokemon("Jigglypuff", "Normal"));
//
//        PokemonIterator iterator = pokedex.createIterator();
//
//        while (iterator.hasNext()){
//            Pokemon pokemon = iterator.next();
//            if (pokemon != null) System.out.println("Pokémon: " + pokemon.getName() +
//                    ", Type: " + pokemon.getType());
//        }

        CardCollection deck = new CardCollection();

        // Agregar algunas cartas a la colección
        deck.addCard(new Card("As de Corazones", 1));
        deck.addCard(new Card("Rey de Corazones", 13));
        deck.addCard(new Card("Reina de Corazones", 12));
        deck.addCard(new Card("Jota de Corazones", 11));

        System.out.println("Recorriendo la colección de cartas:");

        CardIterator iterator = deck.createIterator();

        while (iterator.hasNext()){
            Card card = iterator.next();
            if (card != null) System.out.println("Card: " + card.getName() + ", Valor: " + card.getValue());
        }

    }
}
