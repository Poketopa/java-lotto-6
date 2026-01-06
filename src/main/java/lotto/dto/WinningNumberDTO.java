package lotto.dto;

import lotto.domain.BonusNumber;
import lotto.domain.WinningNumber;

public record WinningNumberDTO(WinningNumber winningNumber, BonusNumber bonusNumber) {
}
