package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoRepository;

public class OutputView {
    public void printBoughtLotto(int buyPrice){
        StringBuilder sb = new StringBuilder("");
        sb.append(LottoRepository.getSize() + "개를 구매했습니다.\n");
        for(Lotto lotto : LottoRepository.getLottos()){
            sb.append("[");
            sb.append(String.join(", ", lotto.getStringList()));
            sb.append("]\n");
        }
        System.out.println(sb);
    }



    public void printThousandError(){
        System.out.println("[ERROR] 구입 금액은 1,000원으로 나누어 떨어져야 합니다.");
    }
}
