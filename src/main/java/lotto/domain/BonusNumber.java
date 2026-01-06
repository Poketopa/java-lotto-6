package lotto.domain;

import lotto.util.WinningCalculator;

public class BonusNumber {
    private final int bonusNumber;

    public BonusNumber(int bonusNumber, WinningNumber winningNumber) {
        validate(bonusNumber, winningNumber);
        this.bonusNumber = bonusNumber;
    }

    private void validate(int bonusNumber, WinningNumber winningNumber){
        if(bonusNumber < 1
        || bonusNumber > 45){
            throw new IllegalArgumentException();
        }
        if(winningNumber.contains(bonusNumber)){
            throw new IllegalArgumentException();
        }
    }

    public boolean checkBonusNumber(int input){
        if(input == bonusNumber) return true;
        return false;
    }
}
