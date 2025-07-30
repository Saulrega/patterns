package patterns.behavioral.iterator.cards;

public class CardIterator implements Iterator<Card>{

    private final CardCollection cards;
    private int current = 0;

    public CardIterator(CardCollection cards) {
        this.cards = cards;
    }

    @Override
    public Card next() {
        if (this.hasNext()){
            return this.cards.getCardAt(this.current++);
        }
        return null;
    }

    @Override
    public boolean hasNext() {
        return this.current < this.cards.size();
    }

    @Override
    public Card current() {
        return this.cards.getCardAt(this.current);
    }
}
