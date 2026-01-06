package lotto.util;

import java.util.ArrayList;
import java.util.List;

public class LottoNumberParser {
    public static List<Integer> parseLottoList(String input){
        String[] split = input.split(",");
        List<Integer> lottoNumbers = new ArrayList<>();
        for(String str : split){
            lottoNumbers.add(Integer.parseInt(str));
        }
        return lottoNumbers;
    }
}
