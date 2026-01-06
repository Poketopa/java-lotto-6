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

        WinningNumber winningNumber = new WinningNumber(inputView.inputWinningNumber());
        BonusNumber bonusNumber = new BonusNumber(inputView.inputBonusNumber());

        WinningCalculator.calculatePNL(winningNumber, bonusNumber);

    }
}
