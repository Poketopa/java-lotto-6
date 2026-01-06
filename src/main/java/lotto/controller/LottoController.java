package lotto.controller;

import java.math.BigInteger;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.WinningNumber;
import lotto.dto.WinningNumberDTO;
import lotto.util.LottoMaker;
import lotto.util.LottoNumberParser;
import lotto.util.WinningCalculator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    InputView inputView;
    OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run(){
        int lottoAmount = getLottoAmount();

        LottoMaker.makeLotto(lottoAmount);
        outputView.printBoughtLotto();

        WinningNumber winningNumber;
        BonusNumber bonusNumber;
        winningNumber = getWinningNumber();
        bonusNumber = getBonusNumber(winningNumber);

        WinningNumberDTO result = new WinningNumberDTO(winningNumber, bonusNumber);
        long winnigSum = WinningCalculator.calculatePNL(result.winningNumber(), result.bonusNumber());

        String profitRate = WinningCalculator.calculateWinnigRate(lottoAmount, winnigSum);

        outputView.printResult(profitRate);
    }

    private BonusNumber getBonusNumber(WinningNumber winningNumber) {
        BonusNumber bonusNumber;
        while(true){
            try{
                bonusNumber = new BonusNumber(inputView.inputBonusNumber(), winningNumber);
                break;
            } catch(IllegalArgumentException e){
                outputView.printBonusNumberError();
            }
        }
        return bonusNumber;
    }

    private WinningNumber getWinningNumber() {
        WinningNumber winningNumber;
        while(true){
            try{
                winningNumber = new WinningNumber(inputView.inputWinningNumber());
                break;
            } catch(IllegalArgumentException e){
                outputView.printWinnigNumberError();
            }
        }
        return winningNumber;
    }

    private int getLottoAmount() {
        int lottoAmount;
        while(true){
            try{
                lottoAmount = inputView.inputBuyPrice();
                break;
            } catch (IllegalArgumentException e){
                outputView.printThousandError();
            }
        }
        return lottoAmount;
    }
}
