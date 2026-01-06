package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoRepository;

public class LottoMaker {
    public static void makeLotto(int lottoQuantity){
        for(int i=0;i<lottoQuantity;i++){
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            List<Integer> list = new ArrayList<>();
            for(Integer number : numbers){
                list.add(number);
            }
            Collections.sort(list);
            Lotto lotto = new Lotto(list);
            LottoRepository.add(lotto);
        }
    }
}
