package patterns.behavioral.iterator.example;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

public class PokemonCollection {

    private final List<Pokemon> pokemons = new ArrayList<>();


    public void addPokemon(Pokemon pokemon){
        this.pokemons.add(pokemon);
    }

    public Pokemon getPokemonAt(int index){
         if(index>0 & index < this.pokemons.size()){
             return this.pokemons.get(index);
         }
         return null;
    }

    public int size(){
        return this.pokemons.size();
    }

    public PokemonIterator createIterator(){
        return new PokemonIterator(this);
    }
}
