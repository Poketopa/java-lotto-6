package lotto.util;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoRepository;
import lotto.domain.Price;
import lotto.domain.WinningMap;
import lotto.domain.WinningNumber;

public class WinningCalculator {
    public static long calculatePNL(WinningNumber winningNumber, BonusNumber bonusNumber){
        for(Price price : Price.values()){
            WinningMap.winningMap.put(price, 0);
        }

        for(Lotto lotto : LottoRepository.getLottos()){
            checkWinning(winningNumber, bonusNumber, lotto);
        }

        long winningPrizeSum = calculateWinningPrize(WinningMap.winningMap);
        return winningPrizeSum;
    }

    private static void checkWinning(WinningNumber winningNumber, BonusNumber bonusNumber, Lotto lotto) {
        int correctCount = 0;
        boolean bonusCorrect = false;
        for(Integer number : lotto.getNumbers()) {
            if (winningNumber.contains(number)) {
                correctCount += 1;
            }
            if (bonusNumber.checkBonusNumber(number)) {
                bonusCorrect = true;
            }
        }
        checkWinning(WinningMap.winningMap, correctCount, bonusCorrect);
    }

    private static long calculateWinningPrize(Map<Price, Integer> winningMap){
        long sum = 0;
        for(Price price : Price.values()){
            int count = winningMap.get(price);
            sum += count * price.getPrice();
        }
        return sum;
    }

    private static void checkWinning(Map<Price, Integer> map, int correctCount, boolean bonusCorrect){
        for(Price price : Price.values()){
            if(correctCount == price.getCorrect()
            && bonusCorrect == price.isBonus()){
                map.put(price, map.get(price) + 1);
            }
        }
    }

    public static String calculateWinnigRate(long lottoAmount, long sum){
        long originalPrice = lottoAmount * 1000;

        double returnRate = ((double)sum / (double)originalPrice) * 100;

        String formattedYield = String.format("%.1f", returnRate);

        return formattedYield;
    }
}
