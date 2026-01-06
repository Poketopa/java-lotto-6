package lotto.domain;

public class BonusNumber {
    private final int bonusNumber;

    public BonusNumber(int bonusNumber) {
        validate(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    private void validate(int bonusNumber){
        if(bonusNumber < 1
        || bonusNumber > 45){
            throw new IllegalArgumentException();
        }
    }

    public boolean checkBonusNumber(int input){
        if(input == bonusNumber) return true;
        return false;
    }
}
