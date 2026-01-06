package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.util.LottoNumberParser;

public class InputView {
    public int inputBuyPrice(){
        System.out.println("구입금액을 입력해 주세요.");
        int price = Integer.parseInt(Console.readLine());
        if(price % 1000 != 0){
            throw new IllegalArgumentException();
        }
        System.out.println();
        return price / 1000;
    }

    public List<Integer> inputWinningNumber(){
        System.out.println("당첨 번호를 입력해 주세요.");
        List<Integer> lottoNumber = LottoNumberParser.parseLottoList(Console.readLine());
        System.out.println();
        return lottoNumber;
    }

    public int inputBonusNumber(){
        System.out.println("보너스 번호를 입력해 주세요.");
        int bonusNumber = Integer.parseInt(Console.readLine());
        System.out.println();
        return bonusNumber;
    }
}
