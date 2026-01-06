package lotto.controller;

import lotto.util.LottoMaker;
import lotto.util.LottoNumberParser;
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
    }
}
