package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoRepository;
import lotto.domain.Price;
import lotto.domain.WinningMap;

public class OutputView {
    public void printBoughtLotto(){
        StringBuilder sb = new StringBuilder("");
        sb.append(LottoRepository.getSize() + "개를 구매했습니다.\n");
        for(Lotto lotto : LottoRepository.getLottos()){
            sb.append("[");
            sb.append(String.join(", ", lotto.getStringList()));
            sb.append("]\n");
        }
        System.out.println(sb);
    }

    public void printResult(String profitRate){
        StringBuilder sb = new StringBuilder("");
        sb.append("당첨 통계\n---\n"
                + "3개 일치 (5,000원) - "+ WinningMap.winningMap.get(Price.FIFTH)+"개\n"
                + "4개 일치 (50,000원) - "+WinningMap.winningMap.get(Price.FOURTH)+"개\n"
                + "5개 일치 (1,500,000원) - "+WinningMap.winningMap.get(Price.THIRD)+"개\n"
                + "5개 일치, 보너스 볼 일치 (30,000,000원) - "+WinningMap.winningMap.get(Price.SECOND)+"개\n"
                + "6개 일치 (2,000,000,000원) - "+WinningMap.winningMap.get(Price.FIRST)+"개\n");
        sb.append("총 수익률은 " + profitRate + "%입니다.");
        System.out.print(sb);

    }



    public void printThousandError(){
        System.out.println("[ERROR] 구입 금액은 1,000원으로 나누어 떨어져야 합니다.");
    }

    public void printWinnigNumberError(){
        System.out.println("[ERROR] 올바르지 않은 당첨 번호입니다.");
    }

    public void printBonusNumberError(){
        System.out.println("[ERROR] 올바르지 않은 보너스 번호입니다.");
    }
}
