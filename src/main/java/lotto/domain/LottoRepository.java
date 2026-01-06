package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoRepository {
    private static List<Lotto> lottos = new ArrayList<>();

    public static void add(Lotto lotto){
        lottos.add(lotto);
    }

    public static List<Lotto> getLottos(){
        return Collections.unmodifiableList(lottos);
    }

    public static int getSize(){
        return lottos.size();
    }
}
