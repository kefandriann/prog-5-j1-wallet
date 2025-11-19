package model;

public class CardHolder {
    private String cardId;

    public CardHolder(String cardId){
        this.cardId = cardId;
    }

    public boolean isEmpty(){
        return cardId == null;
    }

    public Card addCard(Card card){
        cardId = card.getId();
        return card;
    }
}
