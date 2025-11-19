package model;

public class Money {
    private final String change;
    private Double amount;

    public Money(String change, Double amount){
        this.change = change;
        this.amount = amount;
    }

    public Double getAmount(){
        return amount;
    }

    public void setAmount(Double amount){
        this.amount = amount;
    }
}
