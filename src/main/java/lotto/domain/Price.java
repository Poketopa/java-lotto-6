package lotto.domain;

public enum Price {
    FIRST(2000000000, 6, false),
    SECOND(30000000, 5, true),
    THIRD(1500000, 5, false),
    FOURTH(50000, 4, false),
    FIFTH(5000, 3, false);

    Price(int price, int correct, boolean bonus) {
        this.price = price;
        this.correct = correct;
        this.bonus = bonus;
    }

    private int price;
    private int correct;
    private boolean bonus;

    public int getPrice(){
        return price;
    }

    public int getCorrect() {
        return correct;
    }

    public boolean isBonus() {
        return bonus;
    }
}
