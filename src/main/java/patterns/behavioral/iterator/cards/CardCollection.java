package patterns.behavioral.iterator.cards;

import patterns.behavioral.iterator.example.Pokemon;
import patterns.behavioral.iterator.example.PokemonIterator;

import java.util.ArrayList;
import java.util.List;

public class CardCollection {

    private final List<Card> cards = new ArrayList<>();

    public void addCard(Card pokemon){
        this.cards.add(pokemon);
    }

    public Card getCardAt(int index){
        if(index>0 & index < this.cards.size()){
            return this.cards.get(index);
        }
        return null;
    }

    public int size(){
        return this.cards.size();
    }

    public CardIterator createIterator(){
        return new CardIterator(this);
    }
}
