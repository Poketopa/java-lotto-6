package lotto.controller;

import java.math.BigInteger;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.WinningNumber;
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
        int lottoAmount;
        while(true){
            try{
                lottoAmount = inputView.inputBuyPrice();
                break;
            } catch (IllegalArgumentException e){
                outputView.printThousandError();
            }
        }

        LottoMaker.makeLotto(lottoAmount);
        outputView.printBoughtLotto();

        WinningNumber winningNumber;
        BonusNumber bonusNumber;
        while(true){
            try{
                winningNumber = new WinningNumber(inputView.inputWinningNumber());
                break;
            } catch(IllegalArgumentException e){
                outputView.printWinnigNumberError();
            }
        }

        while(true){
            try{
                bonusNumber = new BonusNumber(inputView.inputBonusNumber(), winningNumber);
                break;
            } catch(IllegalArgumentException e){
                outputView.printBonusNumberError();
            }
        }
        long winnigSum = WinningCalculator.calculatePNL(winningNumber, bonusNumber);

        String profitRate = WinningCalculator.calculateWinnigRate(lottoAmount, winnigSum);

        outputView.printResult(profitRate);
    }
}
