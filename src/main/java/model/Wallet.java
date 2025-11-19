package model;

public class Wallet {
    private String id;
    private Money money;
    private Color color;
    private Weight weight;
    private Brand brand;
    private CardHolder cardHolder;

    public Wallet(String id, Money money, Color color, Brand brand, Weight weight, CardHolder cardHolder){
        this.id = id;
        this.money = money;
        this.color = color;
        this.brand = brand;
        this.weight = weight;
        this.cardHolder = cardHolder;
    }

    public Money getMoney(Double amount){
        Double newAmount = money.getAmount() - amount;
        this.money.setAmount(newAmount);
        return this.money;
    }

    public Money addMoney(Double amount){
        Double newAmount = money.getAmount() + amount;
        this.money.setAmount(newAmount);
        return this.money;
    }

    public Money checkMoney(){
        return money;
    }

    public Card addCard(Card card){
        if (cardHolder.isEmpty()){
            cardHolder.addCard(card);
            return card;
        } else throw new IllegalArgumentException("There is already a card in here.");
    }
}
