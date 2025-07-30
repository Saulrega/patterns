package patterns.behavioral.iterator.example;

public class PokemonIterator implements Iterator<Pokemon>{

    private final PokemonCollection collection;
    private int position = 0;

    public PokemonIterator(PokemonCollection collection) {
        this.collection = collection;
    }

    @Override
    public Pokemon next() {
        if (this.hasNext()){
            return this.collection.getPokemonAt(this.position++);
        }
        return null;
    }

    @Override
    public boolean hasNext() {
        return this.position < this.collection.size();
    }

    @Override
    public Pokemon current() {
        return this.collection.getPokemonAt(this.position);
    }
}
